package com.fasttrack.services.imp;

import com.fasttrack.entities.auth.User;
import com.fasttrack.entities.booking.Booking;
import com.fasttrack.entities.support.Comment;
import com.fasttrack.entities.support.CommentAttachment;
import com.fasttrack.entities.support.Ticket;
import com.fasttrack.entities.support.TicketAttachment;
import com.fasttrack.exceptions.EntityNotFoundException;
import com.fasttrack.exceptions.ValidationException;
import com.fasttrack.mappers.TicketMapper;
import com.fasttrack.models.PageDetails;
import com.fasttrack.models.request.CommentRequest;
import com.fasttrack.models.request.TicketRequest;
import com.fasttrack.models.response.TicketResponse;
import com.fasttrack.parameters.R2Params;
import com.fasttrack.repositories.BookingRepository;
import com.fasttrack.repositories.CommentAttachmentRepository;
import com.fasttrack.repositories.TicketAttachmentRepository;
import com.fasttrack.repositories.TicketRepository;
import com.fasttrack.services.LoggedUserService;
import com.fasttrack.services.TicketService;
import com.fasttrack.utils.CollectionsUtil;
import com.fasttrack.utils.builders.PageableBuilder;
import com.fasttrack.utils.enumeration.TicketStatus;
import com.fasttrack.utils.services.CloudflareR2Service;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TicketServiceImp implements TicketService {
    private final TicketRepository ticketRepository;
    private final BookingRepository bookingRepository;
    private final TicketAttachmentRepository ticketAttachmentRepository;
    private final TicketMapper ticketMapper;
    private final LoggedUserService loggedUserService;
    private final CloudflareR2Service cloudflareR2Service;
    private final R2Params r2Params;

    @Override
    @Transactional
    public TicketResponse createTicket(TicketRequest request) {
        if (request.getType() == null) {
            throw new ValidationException("ticket.type.required");
        }

        if (request.getType().isBookingRequired() && request.getBookingId() == null) {
            throw new ValidationException("ticket.booking.required");
        }

        Ticket ticket = ticketMapper.fromRequest(request);
        ticket.setStatus(TicketStatus.OPEN);

        if (request.getBookingId() != null) {
            Booking booking = bookingRepository.findById(request.getBookingId())
                    .orElseThrow(() -> new EntityNotFoundException("booking.not.found"));
            ticket.setBooking(booking);
        }

        ticket = ticketRepository.save(ticket);

        if(CollectionsUtil.isNotEmpty(request.getFiles())){
            List<TicketAttachment> attachments = new ArrayList<>();
            for(MultipartFile file : request.getFiles()){
                String key =  cloudflareR2Service.uploadFile(file,getAssetPath(ticket.getId()),r2Params.getBucketName(),true);
                attachments.add(
                        TicketAttachment.builder()
                        .name(file.getOriginalFilename())
                        .link(key)
                        .ticket(ticket)
                        .build()
                );
            }
            ticket.setAttachments(attachments);
            ticketAttachmentRepository.saveAll(attachments);
        }

        return ticketMapper.toResponse(ticket);
    }

    @Override
    public TicketResponse getTicket(String id) {
        return ticketMapper.toResponse(getOne(id));
    }

    @Override
    public List<TicketResponse> getMyTickets() {
        return ticketRepository.findByCreatedBy(loggedUserService.getCurrentUser())
                .stream()
                .map(ticketMapper::toResponse)
                .toList();
    }

    @Override
    public List<TicketResponse> getAllTicket() {
        return ticketRepository.findAll()
                .stream()
                .map(ticketMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional
    public TicketResponse addComment(String ticketId, CommentRequest commentRequest) {
        Ticket ticket = getOne(ticketId);
        Comment comment = ticketMapper.fromRequest(commentRequest);
        comment.setCreator(loggedUserService.getCurrentUser());
        if(CollectionsUtil.isNotEmpty(commentRequest.getFiles())){
            for(MultipartFile file : commentRequest.getFiles()){
                String key =  cloudflareR2Service.uploadFile(file,getAssetPath(ticketId),r2Params.getBucketName(),true);
                comment.addAttachment(
                        CommentAttachment.builder()
                                .name(file.getOriginalFilename())
                                .link(key)
                                .build()
                );
            }
        }
        ticket.addComment(comment);
        ticket = ticketRepository.save(ticket);
        return ticketMapper.toResponse(ticket);
    }

    @Override
    public PageDetails getAllTickets(Integer page, Integer size) {
        return PageDetails.fromPage(
                ticketRepository.findAll(
                        PageableBuilder.newBuilder()
                                .page(page)
                                .size(size)
                                .build()
                )
        );
    }

    @Override
    @Transactional
    public TicketResponse changeStatus(String ticketId, TicketStatus status) {
        Ticket ticket = getOne(ticketId);
        ticket.setStatus(status);
        return ticketMapper.toResponse(ticketRepository.save(ticket));
    }


    /********** private utils **********/
    private Ticket getOne(String id) {
        return ticketRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("ticket.not.found"));
    }

    private String getAssetPath(String id){
        return r2Params.getTicketFolder()+"/"+id;
    }
}

package com.fasttrack.services.imp;

import com.fasttrack.entities.auth.User;
import com.fasttrack.entities.booking.Booking;
import com.fasttrack.entities.support.Comment;
import com.fasttrack.entities.support.Ticket;
import com.fasttrack.exceptions.EntityNotFoundException;
import com.fasttrack.exceptions.ValidationException;
import com.fasttrack.mappers.TicketMapper;
import com.fasttrack.models.PageDetails;
import com.fasttrack.models.request.CommentRequest;
import com.fasttrack.models.request.TicketRequest;
import com.fasttrack.models.response.TicketResponse;
import com.fasttrack.repositories.BookingRepository;
import com.fasttrack.repositories.TicketRepository;
import com.fasttrack.services.LoggedUserService;
import com.fasttrack.services.TicketService;
import com.fasttrack.utils.builders.PageableBuilder;
import com.fasttrack.utils.enumeration.TicketStatus;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TicketServiceImp implements TicketService {
    private final TicketRepository ticketRepository;
    private final BookingRepository bookingRepository;
    private final TicketMapper ticketMapper;
    private final LoggedUserService loggedUserService;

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

        return ticketMapper.toResponse(ticketRepository.save(ticket));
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
}

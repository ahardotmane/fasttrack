package com.fasttrack.services;

import com.fasttrack.models.PageDetails;
import com.fasttrack.models.request.CommentRequest;
import com.fasttrack.models.request.TicketRequest;
import com.fasttrack.models.response.TicketResponse;
import com.fasttrack.utils.enumeration.TicketStatus;

import java.util.List;

public interface TicketService {
    TicketResponse createTicket(TicketRequest request);
    TicketResponse getTicket(String id);
    List<TicketResponse> getMyTickets();
    TicketResponse addComment(String ticketId, CommentRequest commentRequest);
    List<TicketResponse> getAllTicket();
    PageDetails getAllTickets(Integer page,Integer size);
    TicketResponse changeStatus(String ticketId, TicketStatus status);
}

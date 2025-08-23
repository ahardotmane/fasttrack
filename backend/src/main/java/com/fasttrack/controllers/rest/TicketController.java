package com.fasttrack.controllers.rest;

import com.fasttrack.utils.enumeration.TicketStatus;
import com.fasttrack.models.request.CommentRequest;
import com.fasttrack.models.request.TicketRequest;
import com.fasttrack.models.response.TicketResponse;
import com.fasttrack.models.PageDetails;
import com.fasttrack.services.TicketService;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tickets")
@RequiredArgsConstructor
@Tag(name = "TicketController")
public class TicketController {
    private final TicketService ticketService;

    @PostMapping
    public ResponseEntity<TicketResponse> createTicket(@ModelAttribute TicketRequest request) {
        return ResponseEntity.ok(ticketService.createTicket(request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<TicketResponse> getTicket(@PathVariable String id) {
        return ResponseEntity.ok(ticketService.getTicket(id));
    }

    @GetMapping
    public ResponseEntity<List<TicketResponse>> getMyTickets() {
        return ResponseEntity.ok(ticketService.getMyTickets());
    }

    @GetMapping("/all")
    public ResponseEntity<List<TicketResponse>> getAllTicket() {
        return ResponseEntity.ok(ticketService.getAllTicket());
    }

    @GetMapping("/paged")
    public ResponseEntity<PageDetails> getAllTickets(@RequestParam(defaultValue = "0") Integer page,
                                                     @RequestParam(defaultValue = "10") Integer size) {
        return ResponseEntity.ok(ticketService.getAllTickets(page, size));
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<TicketResponse> changeStatus(@PathVariable String id,
                                                       @RequestParam TicketStatus status) {
        return ResponseEntity.ok(ticketService.changeStatus(id, status));
    }

    @PostMapping("/{id}/comment")
    public ResponseEntity<TicketResponse> addComment(@PathVariable String id,
                                                     @ModelAttribute CommentRequest request) {
        return ResponseEntity.ok(ticketService.addComment(id, request));
    }
}
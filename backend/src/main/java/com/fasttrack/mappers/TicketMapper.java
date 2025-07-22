package com.fasttrack.mappers;

import com.fasttrack.entities.support.Comment;
import com.fasttrack.entities.support.Ticket;
import com.fasttrack.models.request.CommentRequest;
import com.fasttrack.models.request.TicketRequest;
import com.fasttrack.models.response.CommentResponse;
import com.fasttrack.models.response.TicketResponse;
import com.fasttrack.utils.enumeration.TicketStatus;
import com.fasttrack.utils.enumeration.TicketType;
import com.fasttrack.utils.services.LocaleService;
import org.mapstruct.*;
import org.springframework.beans.factory.annotation.Autowired;

@Mapper(
        componentModel = MappingConstants.ComponentModel.SPRING,
        unmappedTargetPolicy = ReportingPolicy.IGNORE
)
public abstract class TicketMapper {

    @Autowired
    protected LocaleService localService;

    @Mapping(source = "type", target = "typeLabel", qualifiedByName = "adaptType")
    @Mapping(source = "status", target = "statusLabel", qualifiedByName = "adaptStatus")
    public abstract TicketResponse toResponse(Ticket ticket);

    public abstract Ticket fromRequest(TicketRequest request);

    public abstract Ticket partialUpdate(TicketRequest request, @MappingTarget Ticket ticket);

    public abstract Comment fromRequest(CommentRequest request);

    public abstract CommentResponse toResponse(Comment comment);

    @Named("adaptType")
    protected String adaptType(TicketType type) {
        if (type == null) return null;
        return localService.getMessage(type.getLabel());
    }

    @Named("adaptStatus")
    protected String adaptStatus(TicketStatus status) {
        if (status == null) return null;
        return localService.getMessage(status.getLabel());
    }
}

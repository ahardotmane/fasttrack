package com.fasttrack.entities.support;

import com.fasttrack.entities.audit.AbstractAudit;
import com.fasttrack.entities.booking.Booking;
import com.fasttrack.utils.CollectionsUtil;
import com.fasttrack.utils.converters.StringListColonConverter;
import com.fasttrack.utils.enumeration.TicketStatus;
import com.fasttrack.utils.enumeration.TicketType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.UuidGenerator;

import java.util.ArrayList;
import java.util.List;

@Table(name = "ticket_comments")
@Entity
@Getter
@Setter
@DynamicUpdate
@DynamicInsert
public class Ticket extends AbstractAudit {
    @Id
    @GeneratedValue
    @UuidGenerator
    @Column(name = "id", updatable = false, nullable = false)
    private String id;

    @Column(columnDefinition = "LONGTEXT")
    private String description;

    @Column(length = 120)
    private String title;

    @Enumerated(EnumType.STRING)
    private TicketType type;

    @Enumerated(EnumType.STRING)
    private TicketStatus status;

    @ManyToOne
    @JoinColumn(name = "booking_id",columnDefinition = "VARCHAR(255)")
    private Booking booking;

    @Column(name="is_urgent",columnDefinition = "TINYINT(1) default 0")
    private Boolean urgent;

    @OneToMany(mappedBy = "ticket",cascade = CascadeType.ALL)
    private List<Comment> comments;

    @OneToMany(mappedBy = "ticket",cascade = CascadeType.ALL)
    private List<TicketAttachment> attachments;

    public void addComment(Comment comment){
        if(comment==null) return;
        if(CollectionsUtil.isEmpty(comments))
            comments = new ArrayList<>();
        comments.add(comment);
        comment.setTicket(this);
    }
}

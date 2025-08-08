package com.fasttrack.entities.support;

import com.fasttrack.entities.auth.User;
import com.fasttrack.utils.converters.StringListColonConverter;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Table(name = "ticket")
@Entity
@Getter
@Setter
@DynamicUpdate
@DynamicInsert
public class Comment {
    @Id
    @Column(name = "id", nullable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(columnDefinition = "LONGTEXT")
    private String comment;

    @ManyToOne
    @JoinColumn(name = "creator_id")
    private User creator;

    @Temporal(TemporalType.TIMESTAMP)
    @CreationTimestamp
    private Date time;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(columnDefinition = "VARCHAR(255)")
    private Ticket ticket;

    @OneToMany(mappedBy = "comment",cascade = CascadeType.ALL)
    private List<CommentAttachment> attachments;

    public void addAttachment(CommentAttachment attachment){
        if(attachments==null) attachments = new ArrayList<>();
        attachment.setComment(this);
        attachments.add(attachment);
    }
}

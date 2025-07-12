package com.fasttrack.entities.support;

import com.fasttrack.entities.auth.User;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;

import java.util.Date;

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
}

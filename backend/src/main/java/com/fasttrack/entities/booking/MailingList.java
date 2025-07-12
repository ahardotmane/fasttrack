package com.fasttrack.entities.booking;

import com.fasttrack.entities.audit.AbstractAudit;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;

import java.util.Date;

@Table(name = "mailing_list")
@Entity
@Getter
@Setter
@DynamicUpdate
@DynamicInsert
public class MailingList {
    @Id
    @Column(name = "email", nullable = false)
    private String email;

    @Temporal(TemporalType.TIMESTAMP)
    @CreationTimestamp
    private Date time;
}
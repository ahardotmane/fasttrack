package com.fasttrack.entities.audit;

import com.fasttrack.utils.enumeration.HistoryLogAction;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.util.Date;

import static jakarta.persistence.GenerationType.IDENTITY;

@Entity
@Table(name = "history_log")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class HistoryLog {
    @Id
    @GeneratedValue(strategy = IDENTITY)
    @Column(name = "id", unique = true, nullable = false)
    private Integer id;

    @Enumerated(EnumType.STRING)
    private HistoryLogAction action;

    private String username;

    @Column(length = 40,name = "inserted_id")
    private String insertedId;

    @Column(length = 100,name = "entity_name")
    private String entityName;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "created_at", length = 19)
    @CreationTimestamp
    private Date createdAt;
}
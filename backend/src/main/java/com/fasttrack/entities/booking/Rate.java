package com.fasttrack.entities.booking;

import com.fasttrack.entities.audit.AbstractAudit;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;

@Table(name = "rate")
@Entity
@Getter
@Setter
@DynamicUpdate
@DynamicInsert
public class Rate extends AbstractAudit {
    @Id
    @Column(name = "id", nullable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column
    private Float star;

    @Column(columnDefinition = "LONGTEXT")
    private String description;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "booking_id",columnDefinition = "VARCHAR(255)")
    private Booking booking;

    @Column(name="hidden",columnDefinition = "TINYINT(1) default 0")
    private Boolean hidden;
}

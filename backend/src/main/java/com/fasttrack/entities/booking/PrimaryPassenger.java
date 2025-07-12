package com.fasttrack.entities.booking;

import com.fasttrack.entities.embeddables.PhoneNumber;
import com.fasttrack.utils.enumeration.AdultyType;
import com.fasttrack.utils.enumeration.FlightClassType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;

import java.util.Date;

@Table(name = "primary_passenger")
@Entity
@Getter
@Setter
@DynamicUpdate
@DynamicInsert
public class PrimaryPassenger {
    @Id
    @Column(name = "id", nullable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private String firstname;

    @Column(nullable = false)
    private String lastname;

    @Column(nullable = false)
    private Date birthDay;

    @Column(nullable = false)
    private String email;

    @Embedded
    @Column(nullable = false)
    private PhoneNumber phone;

    @Enumerated(EnumType.STRING)
    private FlightClassType flightType;

    @Column(nullable = false)
    private AdultyType type;

    @Column(name = "has_disability", columnDefinition = "tinyint(1) default 0")
    private Boolean hasDisability;
}

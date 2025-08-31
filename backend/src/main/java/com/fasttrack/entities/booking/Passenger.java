package com.fasttrack.entities.booking;

import com.fasttrack.utils.enumeration.AdultyType;
import com.fasttrack.utils.enumeration.FlightClassType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Table(name = "passenger")
@Entity
@Getter
@Setter
public class Passenger {
    @Id
    @Column(name = "id", nullable = false,unique = true)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private String firstname;

    @Column(nullable = false)
    private String lastname;

    @Column(nullable = false)
    private Date birthDay;

    @Enumerated(EnumType.STRING)
    private FlightClassType flightType;

    @Column(nullable = false)
    private AdultyType type;

    @Column(name = "has_disability", columnDefinition = "tinyint(1) default 0")
    private Boolean hasDisability;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "booking_id")
    private Booking booking;
}

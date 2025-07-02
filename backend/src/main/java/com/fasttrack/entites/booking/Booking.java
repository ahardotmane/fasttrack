package com.fasttrack.entites.booking;

import com.fasttrack.entites.plan.Plan;
import com.fasttrack.entites.auth.User;
import com.fasttrack.entites.embeddables.PhoneNumber;
import com.fasttrack.utils.converters.StringListColonConverter;
import com.fasttrack.utils.enumeration.BookingStatus;
import com.fasttrack.utils.enumeration.ServiceType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Table(name = "booking")
@Entity
@Getter
@Setter
public class Booking {
    @Id
    @Column(name = "id", nullable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(length = 25)
    private String airport;

    @Enumerated(EnumType.STRING)
    private ServiceType type;

    private Integer luggageNumber;

    @Column(name="luggage_assistance",columnDefinition = "TINYINT(1) default 0")
    private Boolean luggageAssistance;

    @Column(name = "tickets")
    @Convert(converter = StringListColonConverter.class)
    private List<String> flightTickets;

    @Column(name="has_pets",columnDefinition = "TINYINT(1) default 0")
    private Boolean hasPet;

    @Column(name = "status")
    @Enumerated(EnumType.STRING)
    private BookingStatus status;

    @Column(columnDefinition = "TEXT")
    private String note;

    @Column(columnDefinition = "TEXT")
    private String driverNote;

    @Column(nullable = false)
    private String firstname;

    @Column(nullable = false)
    private String lastname;

    @Column(nullable = false)
    private String email;

    @Embedded
    @Column(nullable = false)
    private PhoneNumber phone;

    @ManyToOne
    @JoinColumn(name = "primary_passenger_id")
    private PrimaryPassenger primaryPassenger;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "booking", cascade = CascadeType.ALL)
    private List<Passenger> passengers = new ArrayList<>();

    @ManyToOne
    @JoinColumn(name = "plan_id")
    private Plan plan;

    @ManyToOne
    @JoinColumn(name = "creator_id")
    private User creator;

    @Column(name="active",columnDefinition = "TINYINT(1) default 1")
    private Boolean active;
}

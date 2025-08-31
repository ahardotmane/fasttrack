package com.fasttrack.entities.booking;

import com.fasttrack.entities.audit.AbstractAudit;
import com.fasttrack.entities.plan.Plan;
import com.fasttrack.entities.auth.User;
import com.fasttrack.entities.embeddables.PhoneNumber;
import com.fasttrack.entities.support.Ticket;
import com.fasttrack.utils.converters.jpa.StringListColonConverter;
import com.fasttrack.utils.enumeration.BookingStatus;
import com.fasttrack.utils.enumeration.ServiceType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.UuidGenerator;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Table(name = "booking")
@Entity
@Getter
@Setter
@DynamicUpdate
@DynamicInsert
public class Booking extends AbstractAudit {
    @Id
    @GeneratedValue
    @UuidGenerator
    @Column(name = "id", updatable = false, nullable = false)
    private String id;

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

    private Date date;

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

    @OneToMany(fetch = FetchType.LAZY,mappedBy = "booking", cascade = CascadeType.ALL,orphanRemoval = true)
    private List<Passenger> passengers = new ArrayList<>();

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "booking", cascade = CascadeType.ALL)
    private List<Ticket> tickets = new ArrayList<>();

    @ManyToOne
    @JoinColumn(name = "plan_id")
    private Plan plan;

    @ManyToOne
    @JoinColumn(name = "creator_id")
    private User creator;

    @OneToOne(fetch = FetchType.LAZY,mappedBy = "booking")
    private Rate rate;

    @Column(name="active",columnDefinition = "TINYINT(1) default 1")
    private Boolean active;

    private Float price;

    public void addPassengers(List<Passenger> list){
        list.forEach(e->e.setBooking(this));
        this.passengers.clear();
        this.passengers.addAll(list);
    }

    public void addPassenger(Passenger passenger){
        if(this.passengers==null) this.passengers = new ArrayList<>();
        passenger.setBooking(this);
        this.passengers.add(passenger);
    }
}

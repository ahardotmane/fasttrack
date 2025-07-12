package com.fasttrack.services.imp;

import com.fasttrack.entities.booking.Booking;
import com.fasttrack.entities.booking.MailingList;
import com.fasttrack.entities.booking.Passenger;
import com.fasttrack.entities.booking.PrimaryPassenger;
import com.fasttrack.entities.plan.Plan;
import com.fasttrack.exceptions.EntityNotFoundException;
import com.fasttrack.exceptions.ValidationException;
import com.fasttrack.mappers.BookingMapper;
import com.fasttrack.models.request.BookingRequest;
import com.fasttrack.models.response.BookingResponse;
import com.fasttrack.models.response.PlanResponse;
import com.fasttrack.repositories.*;
import com.fasttrack.services.BookingService;
import com.fasttrack.utils.enumeration.BookingStatus;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class BookingServiceImp implements BookingService {
    private final BookingRepository bookingRepository;
    private final PlanRepository planRepository;
    private final PassengerRepository passengerRepository;
    private final PrimaryPassengerRepository primaryPassengerRepository;
    private final MailingListRepository mailingListRepository;
    private final BookingMapper bookingMapper;

    @Override
    @Transactional
    public BookingResponse book(BookingRequest request) {
        // Basic validation
        if (request.getPlanId() == null) {
            throw new ValidationException("plan.id.required");
        }
        if (request.getPrimaryPassengerRequest() == null) {
            throw new ValidationException("primaryPassenger.required");
        }
        if (request.getPassengersRequest() == null || request.getPassengersRequest().isEmpty()) {
            throw new ValidationException("passengers.required");
        }

        Plan plan = planRepository.findById(request.getPlanId())
                .orElseThrow(() -> new EntityNotFoundException("plan.not.found"));

        // Create and save PrimaryPassenger
        PrimaryPassenger primaryPassenger = bookingMapper.fromRequest(request.getPrimaryPassengerRequest());
        primaryPassenger = primaryPassengerRepository.save(primaryPassenger);

        // Create and save Passengers
        List<Passenger> passengers = request.getPassengersRequest().stream()
                .map(bookingMapper::fromRequest)
                .collect(Collectors.toList());
        passengers = passengerRepository.saveAll(passengers);

        // Create Booking from request
        Booking booking = bookingMapper.fromRequest(request);

        // Link entities
        booking.setPlan(plan);
        booking.setPrimaryPassenger(primaryPassenger);
        booking.setPassengers(passengers);

        // Set initial status
        booking.setStatus(BookingStatus.PENDING_PAYMENT);

        // Simulate payment
        boolean paymentSuccess = takePayment(booking);

        if (paymentSuccess) {
            booking.setStatus(BookingStatus.CREATED);
            booking = bookingRepository.save(booking);
        }

        // Save booking (with all relations)
        booking = bookingRepository.save(booking);

        if(request.isAcceptMarketing()){
            addToMailingList(request.getEmail());
        }

        return bookingMapper.toResponse(booking);
    }

    @Override
    public List<PlanResponse> getAllPlans() {
        return planRepository.findAllActive().stream().map(bookingMapper::toResponse).toList();
    }

    /***************** private Utils ***********/

    // Simulate payment logic (dummy)
    private boolean takePayment(Booking booking) {
        // For now, always succeed
        return true;
    }

    private void addToMailingList(String email){
        MailingList old = mailingListRepository.findById(email).orElse(null);
        if(old==null){
            MailingList toInsert = new MailingList();
            toInsert.setEmail(email);
            mailingListRepository.save(toInsert);
        }
    }
}

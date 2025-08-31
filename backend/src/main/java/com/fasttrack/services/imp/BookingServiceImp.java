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
import com.fasttrack.models.request.UpdateBookingRequest;
import com.fasttrack.models.response.BookingResponse;
import com.fasttrack.models.response.PlanResponse;
import com.fasttrack.models.response.UnitBookingResponse;
import com.fasttrack.repositories.*;
import com.fasttrack.services.BookingService;
import com.fasttrack.services.LoggedUserService;
import com.fasttrack.utils.CollectionsUtil;
import com.fasttrack.utils.enumeration.AdultyType;
import com.fasttrack.utils.enumeration.BookingStatus;
import com.fasttrack.utils.services.EmailService;
import com.fasttrack.utils.services.LocaleService;
import com.fasttrack.utils.views.TemplateEngine;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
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
    private final LoggedUserService loggedUserService;
    private final EmailService emailService;
    private final LocaleService localeService;
    private final TemplateEngine templateEngine;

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

        Plan plan = planRepository.findById(request.getPlanId())
                .orElseThrow(() -> new EntityNotFoundException("plan.not.found"));

        // Create and save PrimaryPassenger
        PrimaryPassenger primaryPassenger = bookingMapper.fromRequest(request.getPrimaryPassengerRequest());
        primaryPassenger = primaryPassengerRepository.save(primaryPassenger);

        // Create Booking from request
        Booking booking = bookingMapper.fromRequest(request);
        booking.setPlan(plan);
        booking.setPrimaryPassenger(primaryPassenger);

        List<Passenger> passengers = request.getPassengersRequest().stream()
                .map(bookingMapper::fromRequest)
                .toList();

        booking.setStatus(BookingStatus.PENDING_PAYMENT);
        booking.setPrice(generatePrice(plan, passengers));
        booking.setCreator(loggedUserService.getCurrentUser());

        passengers.forEach(booking::addPassenger);


        if(request.isAcceptMarketing()){
            addToMailingList(request.getEmail());
        }
        booking = bookingRepository.save(booking);
        sendBookingCreatedEmail(booking);
        return bookingMapper.toResponse(booking);
    }

    @Override
    public List<PlanResponse> getAllPlans() {
        return planRepository.findAllActive().stream().map(bookingMapper::toResponse).toList();
    }

    @Override
    public BookingResponse getBookingById(String id) {
        return bookingMapper.toResponse(bookingRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("booking.not.found")));
    }

    @Override
    public List<UnitBookingResponse> getAllBookings() {
        return bookingRepository.findAll().stream().map(bookingMapper::toUnitResponse).toList();
    }

    @Override
    public UnitBookingResponse updateBooking(String id, UpdateBookingRequest request) {
        Booking existing = bookingRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("booking.not.found"));
        Booking updated = bookingMapper.partialUpdate(request,existing);
        return bookingMapper.toUnitResponse(bookingRepository.save(updated));
    }

    @Override
    public void deleteBooking(String id) {
        bookingRepository.deleteById(id);
    }

    @Override
    public BookingResponse changeStatus(String id, BookingStatus status) {
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("booking.not.found"));
        booking.setStatus(status);
        return bookingMapper.toResponse(bookingRepository.save(booking));
    }

    @Override
    public List<UnitBookingResponse> getBookingsByStatus(BookingStatus status) {
        return bookingRepository.findByStatus(status).stream().map(bookingMapper::toUnitResponse).toList();
    }

    @Override
    public List<UnitBookingResponse> getBookingsByEmail(String email) {
        return bookingRepository.findByEmail(email).stream().map(bookingMapper::toUnitResponse).toList();
    }

    @Override
    public List<UnitBookingResponse> getBookingsByAirport(String airport) {
        return bookingRepository.findByAirport(airport).stream().map(bookingMapper::toUnitResponse).toList();
    }

    @Override
    public List<UnitBookingResponse> getBookingsByDateRange(LocalDateTime from, LocalDateTime to) {
        return bookingRepository.findByCreatedAtBetween(from, to).stream().map(bookingMapper::toUnitResponse).toList();
    }

    @Override
    public List<UnitBookingResponse> getBookingsByPlanId(Integer planId) {
        return bookingRepository.findByPlanId(planId).stream().map(bookingMapper::toUnitResponse).toList();
    }

    @Override
    public List<UnitBookingResponse> getBookingsByPrimaryPassengerId(Integer primaryPassengerId) {
        return bookingRepository.findByPrimaryPassengerId(primaryPassengerId).stream().map(bookingMapper::toUnitResponse).toList();
    }

    @Override
    public List<UnitBookingResponse> getBookingsByCreatorId(Integer userId) {
        return bookingRepository.findByCreatorId(userId).stream().map(bookingMapper::toUnitResponse).toList();
    }

    @Override
    public List<UnitBookingResponse> getMyBookings() {
        return bookingRepository.findByCreator(loggedUserService.getCurrentUser()).stream().map(bookingMapper::toUnitResponse).toList();
    }

    @Override
    public BookingResponse toggleActive(String id, boolean active) {
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("booking.not.found"));
        booking.setActive(active);
        return bookingMapper.toResponse(bookingRepository.save(booking));
    }

    @Override
    public BookingResponse updateLuggageAssistance(String id, boolean luggageAssistance) {
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("booking.not.found"));
        booking.setLuggageAssistance(luggageAssistance);
        return bookingMapper.toResponse(bookingRepository.save(booking));
    }

    @Override
    public BookingResponse updateHasPet(String id, boolean hasPet) {
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("booking.not.found"));
        booking.setHasPet(hasPet);
        return bookingMapper.toResponse(bookingRepository.save(booking));
    }

    @Override
    public BookingResponse updateNote(String id, String note) {
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("booking.not.found"));
        booking.setNote(note);
        return bookingMapper.toResponse(bookingRepository.save(booking));
    }

    @Override
    public BookingResponse updateDriverNote(String id, String driverNote) {
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("booking.not.found"));
        booking.setDriverNote(driverNote);
        return bookingMapper.toResponse(bookingRepository.save(booking));
    }

    @Override
    public long countBookings() {
        return bookingRepository.count();
    }

    @Override
    public long countByStatus(BookingStatus status) {
        return bookingRepository.countByStatus(status);
    }

    @Override
    public long countByAirport(String airport) {
        return bookingRepository.countByAirport(airport);
    }

    @Override
    public long countByPlanId(Integer planId) {
        return bookingRepository.countByPlanId(planId);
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

    private Float generatePrice(Plan plan,List<Passenger> passengers){
        if(CollectionsUtil.isEmpty(passengers))
            return plan.getPriceAdult();
        Long countAdult = passengers.stream().filter(e-> AdultyType.ADULT.equals(e.getType())).count()+1;
        Long countChild = passengers.stream().filter(e-> AdultyType.CHILD.equals(e.getType())).count();
        Long countBaby = passengers.stream().filter(e-> AdultyType.BABY.equals(e.getType())).count();
        return countBaby*plan.getPriceBaby()+countChild*plan.getPriceMinor()+countAdult*plan.getPriceAdult();
    }

    private String getBookingBody(String fullName, String bookingId, int passengerCount, String totalPrice) {
        Map<String, Object> params = new HashMap<>();
        params.put("fullName", fullName);
        params.put("bookingId", bookingId);
        params.put("passengerCount", passengerCount);
        params.put("totalPrice", totalPrice);
        params.put("defaultCurrency",CurrencyServiceImp.base);

        params.put("labelBookingTitle", localeService.getMessage("booking.label.title"));
        params.put("labelHello", localeService.getMessage("booking.label.hello"));
        params.put("labelBookingBody", localeService.getMessage("booking.label.body"));
        params.put("labelBookingId", localeService.getMessage("booking.label.id"));
        params.put("labelPassengerCount", localeService.getMessage("booking.label.passenger.count"));
        params.put("labelTotalPrice", localeService.getMessage("booking.label.total.price"));
        params.put("labelFooterNote", localeService.getMessage("booking.label.footer.note"));

        try {
            return templateEngine.renderFile("booking_success.html", params);
        } catch (IOException e) {
            throw new ValidationException("template.not.rendered", e);
        }
    }

    private void sendBookingCreatedEmail(Booking booking) {
        String fullName = booking.getFirstname() + " " + booking.getLastname();
        String bookingId = booking.getId();
        int passengerCount = booking.getPassengers().size()+1;
        String totalPrice = String.valueOf(booking.getPrice());

        String subject = localeService.getMessage("booking.label.title");

        String body = getBookingBody(fullName, bookingId, passengerCount, totalPrice);

        emailService.sendEmailBCCAsync(
                Arrays.asList(booking.getEmail(),booking.getCreator().getEmail()),
                body,
                subject
        );
    }
}

package com.fasttrack.controllers.rest;

import com.fasttrack.models.request.BookingRequest;
import com.fasttrack.models.request.UpdateBookingRequest;
import com.fasttrack.models.response.BookingResponse;
import com.fasttrack.models.response.PlanResponse;
import com.fasttrack.models.response.UnitBookingResponse;
import com.fasttrack.services.BookingService;
import com.fasttrack.utils.enumeration.BookingStatus;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/bookings")
@RequiredArgsConstructor
@Tag(name = "BookingController")
public class BookingController {

    private final BookingService bookingService;

    @PostMapping
    public ResponseEntity<BookingResponse> book(@RequestBody BookingRequest request) {
        return ResponseEntity.ok(bookingService.book(request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<BookingResponse> getById(@PathVariable String id) {
        return ResponseEntity.ok(bookingService.getBookingById(id));
    }

    @GetMapping
    public ResponseEntity<List<UnitBookingResponse>> getAll() {
        return ResponseEntity.ok(bookingService.getAllBookings());
    }

    @PutMapping("/{id}")
    public ResponseEntity<UnitBookingResponse> update(@PathVariable String id, @RequestBody UpdateBookingRequest request) {
        return ResponseEntity.ok(bookingService.updateBooking(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        bookingService.deleteBooking(id);
        return ResponseEntity.ok().build();
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<BookingResponse> changeStatus(@PathVariable String id, @RequestParam BookingStatus status) {
        return ResponseEntity.ok(bookingService.changeStatus(id, status));
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<UnitBookingResponse>> getByStatus(@PathVariable BookingStatus status) {
        return ResponseEntity.ok(bookingService.getBookingsByStatus(status));
    }

    @GetMapping("/email/{email}")
    public ResponseEntity<List<UnitBookingResponse>> getByEmail(@PathVariable String email) {
        return ResponseEntity.ok(bookingService.getBookingsByEmail(email));
    }

    @GetMapping("/airport/{airport}")
    public ResponseEntity<List<UnitBookingResponse>> getByAirport(@PathVariable String airport) {
        return ResponseEntity.ok(bookingService.getBookingsByAirport(airport));
    }

    @GetMapping("/range")
    public ResponseEntity<List<UnitBookingResponse>> getByDateRange(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime from,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime to) {
        return ResponseEntity.ok(bookingService.getBookingsByDateRange(from, to));
    }

    @GetMapping("/plan/{planId}")
    public ResponseEntity<List<UnitBookingResponse>> getByPlanId(@PathVariable Integer planId) {
        return ResponseEntity.ok(bookingService.getBookingsByPlanId(planId));
    }

    @GetMapping("/primary-passenger/{primaryPassengerId}")
    public ResponseEntity<List<UnitBookingResponse>> getByPrimaryPassengerId(@PathVariable Integer primaryPassengerId) {
        return ResponseEntity.ok(bookingService.getBookingsByPrimaryPassengerId(primaryPassengerId));
    }

    @GetMapping("/creator/{userId}")
    public ResponseEntity<List<UnitBookingResponse>> getByCreatorId(@PathVariable Integer userId) {
        return ResponseEntity.ok(bookingService.getBookingsByCreatorId(userId));
    }

    @GetMapping("/my-booking")
    public ResponseEntity<List<UnitBookingResponse>> getMyBookings() {
        return ResponseEntity.ok(bookingService.getMyBookings());
    }

    @PatchMapping("/{id}/active")
    public ResponseEntity<BookingResponse> toggleActive(@PathVariable String id, @RequestParam boolean active) {
        return ResponseEntity.ok(bookingService.toggleActive(id, active));
    }

    @PatchMapping("/{id}/luggage-assistance")
    public ResponseEntity<BookingResponse> updateLuggageAssistance(@PathVariable String id, @RequestParam boolean luggageAssistance) {
        return ResponseEntity.ok(bookingService.updateLuggageAssistance(id, luggageAssistance));
    }

    @PatchMapping("/{id}/has-pet")
    public ResponseEntity<BookingResponse> updateHasPet(@PathVariable String id, @RequestParam boolean hasPet) {
        return ResponseEntity.ok(bookingService.updateHasPet(id, hasPet));
    }

    @PatchMapping("/{id}/note")
    public ResponseEntity<BookingResponse> updateNote(@PathVariable String id, @RequestParam String note) {
        return ResponseEntity.ok(bookingService.updateNote(id, note));
    }

    @PatchMapping("/{id}/driver-note")
    public ResponseEntity<BookingResponse> updateDriverNote(@PathVariable String id, @RequestParam String driverNote) {
        return ResponseEntity.ok(bookingService.updateDriverNote(id, driverNote));
    }

    @GetMapping("/count")
    public ResponseEntity<Long> countAll() {
        return ResponseEntity.ok(bookingService.countBookings());
    }

    @GetMapping("/count/status/{status}")
    public ResponseEntity<Long> countByStatus(@PathVariable BookingStatus status) {
        return ResponseEntity.ok(bookingService.countByStatus(status));
    }

    @GetMapping("/count/airport/{airport}")
    public ResponseEntity<Long> countByAirport(@PathVariable String airport) {
        return ResponseEntity.ok(bookingService.countByAirport(airport));
    }

    @GetMapping("/count/plan/{planId}")
    public ResponseEntity<Long> countByPlan(@PathVariable Integer planId) {
        return ResponseEntity.ok(bookingService.countByPlanId(planId));
    }
    @GetMapping("/plans")
    public ResponseEntity<List<PlanResponse>> getAllPlans() {
        return ResponseEntity.ok(bookingService.getAllPlans());
    }
}

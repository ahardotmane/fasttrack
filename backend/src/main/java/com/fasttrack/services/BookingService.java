package com.fasttrack.services;

import com.fasttrack.models.request.BookingRequest;
import com.fasttrack.models.request.UpdateBookingRequest;
import com.fasttrack.models.response.BookingResponse;
import com.fasttrack.models.response.PlanResponse;
import com.fasttrack.models.response.UnitBookingResponse;
import com.fasttrack.utils.enumeration.BookingStatus;

import java.time.LocalDateTime;
import java.util.List;

public interface BookingService {
    BookingResponse book(BookingRequest request);
    BookingResponse getBookingById(String id);
    List<UnitBookingResponse> getAllBookings();
    UnitBookingResponse updateBooking(String id, UpdateBookingRequest request);
    void deleteBooking(String id);
    BookingResponse changeStatus(String id, BookingStatus status);
    List<UnitBookingResponse> getBookingsByStatus(BookingStatus status);
    List<UnitBookingResponse> getBookingsByEmail(String email);
    List<UnitBookingResponse> getBookingsByAirport(String airport);
    List<UnitBookingResponse> getBookingsByDateRange(LocalDateTime from, LocalDateTime to);
    List<UnitBookingResponse> getBookingsByPlanId(Integer planId);
    List<UnitBookingResponse> getBookingsByPrimaryPassengerId(Integer primaryPassengerId);
    List<UnitBookingResponse> getBookingsByCreatorId(Integer userId);
    List<UnitBookingResponse> getMyBookings();
    BookingResponse toggleActive(String id, boolean active);
    BookingResponse updateLuggageAssistance(String id, boolean luggageAssistance);
    BookingResponse updateHasPet(String id, boolean hasPet);
    BookingResponse updateNote(String id, String note);
    BookingResponse updateDriverNote(String id, String driverNote);
    long countBookings();
    long countByStatus(BookingStatus status);
    long countByAirport(String airport);
    long countByPlanId(Integer planId);
    List<PlanResponse> getAllPlans();
}

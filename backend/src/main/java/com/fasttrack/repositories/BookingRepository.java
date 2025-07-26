package com.fasttrack.repositories;

import com.fasttrack.entities.auth.User;
import com.fasttrack.entities.booking.Booking;
import com.fasttrack.utils.enumeration.BookingStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface BookingRepository extends JpaRepository<Booking, String> {
    List<Booking> findByStatus(BookingStatus status);
    List<Booking> findByEmail(String email);
    List<Booking> findByAirport(String airport);
    List<Booking> findByPlanId(Integer planId);
    List<Booking> findByPrimaryPassengerId(Integer primaryPassengerId);
    List<Booking> findByCreatorId(Integer userId);
    List<Booking> findByCreator(User user);
    List<Booking> findByCreatedAtBetween(LocalDateTime from, LocalDateTime to);
    long countByStatus(BookingStatus status);
    long countByAirport(String airport);
    long countByPlanId(Integer planId);
    boolean existsByEmailAndActiveTrue(String email);
}

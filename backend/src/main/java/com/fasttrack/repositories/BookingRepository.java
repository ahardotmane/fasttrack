package com.fasttrack.repositories;

import com.fasttrack.entities.auth.User;
import com.fasttrack.entities.booking.Booking;
import com.fasttrack.models.jpadto.MapWrapper;
import com.fasttrack.utils.enumeration.BookingStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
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

    @Query("SELECT new com.fasttrack.models.jpadto.MapWrapper(b.status, COUNT(b.id)) " +
            "FROM Booking b " +
            "GROUP BY b.status")
    List<MapWrapper<BookingStatus, Long>> countByStatus();

    @Query("SELECT new com.fasttrack.models.jpadto.MapWrapper(b.plan.code, COUNT(b.id)) " +
            "FROM Booking b " +
            "GROUP BY b.plan.code")
    List<MapWrapper<String, Long>> countByPlan();

    @Query("SELECT new com.fasttrack.models.jpadto.MapWrapper(FUNCTION('MONTH', b.createdAt), COUNT(b.id)) " +
            "FROM Booking b " +
            "WHERE FUNCTION('YEAR', b.createdAt) = FUNCTION('YEAR', CURRENT_DATE) " +
            "GROUP BY FUNCTION('MONTH', b.createdAt) " +
            "ORDER BY FUNCTION('MONTH', b.createdAt)")
    List<MapWrapper<Integer, Long>> countByMonthInCurrentYear();
}

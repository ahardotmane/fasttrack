package com.fasttrack.repositories;

import com.fasttrack.entities.auth.User;
import com.fasttrack.entities.support.Ticket;
import com.fasttrack.models.jpadto.MapWrapper;
import com.fasttrack.utils.enumeration.TicketStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TicketRepository extends JpaRepository<Ticket, String> {

    @Query("SELECT t FROM Ticket t WHERE t.createdBy = :user")
    List<Ticket> findByCreatedBy(@Param("user") User user);

    @Query("SELECT new com.fasttrack.models.jpadto.MapWrapper(t.status, COUNT(t.id)) " +
            "FROM Ticket t " +
            "GROUP BY t.status")
    List<MapWrapper<TicketStatus, Long>> countByStatus();
}
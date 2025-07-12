package com.fasttrack.repositories;

import com.fasttrack.entities.booking.PrimaryPassenger;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PrimaryPassengerRepository extends JpaRepository<PrimaryPassenger, Integer> {
}
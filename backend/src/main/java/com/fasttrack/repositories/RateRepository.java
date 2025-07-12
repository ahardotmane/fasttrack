package com.fasttrack.repositories;

import com.fasttrack.entities.auth.User;
import com.fasttrack.entities.booking.Rate;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RateRepository extends JpaRepository<Rate,Integer> {
    @Query(" SELECT r FROM Rate r WHERE r.createdBy=:creator ")
    List<Rate> findAllByCreator(@Param("creator") User user);

    @Query(" SELECT r FROM Rate r WHERE r.hidden=false ")
    List<Rate> findAllActive();
}

package com.fasttrack.repositories;

import com.fasttrack.entities.plan.Plan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PlanRepository extends JpaRepository<Plan, Integer> {
    @Query(" SELECT p FROM Plan p WHERE p.active=true ")
    List<Plan> findAllActive();
}

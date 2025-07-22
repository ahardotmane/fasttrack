package com.fasttrack.repositories;

import com.fasttrack.entities.audit.HistoryLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HistoryLogRepository extends JpaRepository<HistoryLog,Long> {
}

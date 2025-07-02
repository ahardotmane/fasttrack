package com.fasttrack.repositories;

import com.fasttrack.entites.audit.HistoryLog;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HistoryLogRepository extends JpaRepository<HistoryLog,Long> {
}

package com.fasttrack.repositories;

import com.fasttrack.entities.support.TicketAttachment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TicketAttachmentRepository extends JpaRepository<TicketAttachment,Integer> {
}

package com.fasttrack.repositories;

import com.fasttrack.entities.booking.MailingList;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MailingListRepository extends JpaRepository<MailingList,String> {
}

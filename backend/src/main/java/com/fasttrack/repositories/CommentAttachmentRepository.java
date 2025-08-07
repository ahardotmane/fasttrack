package com.fasttrack.repositories;

import com.fasttrack.entities.support.CommentAttachment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CommentAttachmentRepository extends JpaRepository<CommentAttachment,Integer> {
}

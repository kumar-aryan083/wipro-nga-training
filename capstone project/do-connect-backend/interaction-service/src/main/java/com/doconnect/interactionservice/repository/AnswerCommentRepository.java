package com.doconnect.interactionservice.repository;

import com.doconnect.interactionservice.entity.AnswerComment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AnswerCommentRepository extends JpaRepository<AnswerComment, Long> {

    List<AnswerComment> findByAnswerIdAndActiveTrue(Long answerId);

    List<AnswerComment> findByAnswerId(Long answerId);

    List<AnswerComment> findByUserId(Long userId);
}
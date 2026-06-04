package com.doconnect.interactionservice.repository;

import com.doconnect.interactionservice.entity.AnswerLike;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface AnswerLikeRepository extends JpaRepository<AnswerLike, Long> {

    Optional<AnswerLike> findByAnswerIdAndUserId(Long answerId, Long userId);

    boolean existsByAnswerIdAndUserId(Long answerId, Long userId);

    long countByAnswerId(Long answerId);

    List<AnswerLike> findByAnswerId(Long answerId);
}
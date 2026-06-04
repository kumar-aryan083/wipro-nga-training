package com.doconnect.answerservice.repository;

import com.doconnect.answerservice.entity.Answer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AnswerRepository extends JpaRepository<Answer, Long> {

    List<Answer> findByApprovedTrueAndActiveTrue();

    List<Answer> findByQuestionIdAndApprovedTrueAndActiveTrue(Long questionId);

    List<Answer> findByQuestionId(Long questionId);

    List<Answer> findByUserId(Long userId);
}
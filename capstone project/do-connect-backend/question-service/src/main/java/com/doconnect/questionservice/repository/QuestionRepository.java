package com.doconnect.questionservice.repository;

import com.doconnect.questionservice.entity.Question;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface QuestionRepository extends JpaRepository<Question, Long> {

    List<Question> findByApprovedTrueAndActiveTrueAndResolvedFalse();

    List<Question> findByTitleContainingIgnoreCaseOrDescriptionContainingIgnoreCaseOrTopicContainingIgnoreCase(
            String title,
            String description,
            String topic
    );
}
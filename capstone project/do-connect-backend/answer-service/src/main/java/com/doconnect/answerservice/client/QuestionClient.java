package com.doconnect.answerservice.client;

import com.doconnect.answerservice.dto.QuestionResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "question-service")
public interface QuestionClient {

    @GetMapping("/api/questions/{id}")
    QuestionResponse getQuestionById(@PathVariable Long id);
}
package com.doconnect.interactionservice.client;

import com.doconnect.interactionservice.dto.AnswerResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "answer-service")
public interface AnswerClient {

    @GetMapping("/api/answers/{id}")
    AnswerResponse getAnswerById(@PathVariable Long id);
}
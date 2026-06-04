package com.doconnect.answerservice.controller;

import com.doconnect.answerservice.dto.AnswerRequest;
import com.doconnect.answerservice.entity.Answer;
import com.doconnect.answerservice.service.AnswerService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/answers")
public class AnswerController {

    private final AnswerService answerService;

    public AnswerController(AnswerService answerService) {
        this.answerService = answerService;
    }

    @PostMapping
    public Answer createAnswer(@Valid @RequestBody AnswerRequest request) {
        return answerService.createAnswer(request);
    }

    @GetMapping
    public List<Answer> getApprovedActiveAnswers() {
        return answerService.getApprovedActiveAnswers();
    }

    @GetMapping("/all")
    public List<Answer> getAllAnswers() {
        return answerService.getAllAnswers();
    }

    @GetMapping("/{id}")
    public Answer getAnswerById(@PathVariable Long id) {
        return answerService.getAnswerById(id);
    }

    @GetMapping("/question/{questionId}")
    public List<Answer> getApprovedAnswersByQuestionId(@PathVariable Long questionId) {
        return answerService.getApprovedAnswersByQuestionId(questionId);
    }

    @GetMapping("/question/{questionId}/all")
    public List<Answer> getAllAnswersByQuestionId(@PathVariable Long questionId) {
        return answerService.getAllAnswersByQuestionId(questionId);
    }

    @GetMapping("/user/{userId}")
    public List<Answer> getAnswersByUserId(@PathVariable Long userId) {
        return answerService.getAnswersByUserId(userId);
    }

    @PutMapping("/{id}")
    public Answer updateAnswer(@PathVariable Long id, @Valid @RequestBody AnswerRequest request) {
        return answerService.updateAnswer(id, request);
    }

    @DeleteMapping("/{id}")
    public Answer deactivateAnswer(@PathVariable Long id) {
        return answerService.deactivateAnswer(id);
    }

    @PutMapping("/{id}/activate")
    public Answer activateAnswer(@PathVariable Long id) {
        return answerService.activateAnswer(id);
    }

    @PutMapping("/{id}/approve")
    public Answer approveAnswer(@PathVariable Long id) {
        return answerService.approveAnswer(id);
    }

    @PutMapping("/{id}/reject")
    public Answer rejectAnswer(@PathVariable Long id) {
        return answerService.rejectAnswer(id);
    }
}

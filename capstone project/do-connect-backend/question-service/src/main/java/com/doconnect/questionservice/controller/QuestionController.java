package com.doconnect.questionservice.controller;

import com.doconnect.questionservice.dto.QuestionRequest;
import com.doconnect.questionservice.entity.Question;
import com.doconnect.questionservice.service.QuestionService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/questions")
public class QuestionController {

    private final QuestionService questionService;

    public QuestionController(QuestionService questionService) {
        this.questionService = questionService;
    }

    @PostMapping
    public Question createQuestion(@Valid @RequestBody QuestionRequest request) {
        return questionService.createQuestion(request);
    }

    @GetMapping
    public List<Question> getApprovedActiveQuestions() {
        return questionService.getApprovedActiveQuestions();
    }

    @GetMapping("/all")
    public List<Question> getAllQuestions() {
        return questionService.getAllQuestions();
    }

    @GetMapping("/{id}")
    public Question getQuestionById(@PathVariable Long id) {
        return questionService.getQuestionById(id);
    }

    @GetMapping("/search")
    public List<Question> searchQuestions(@RequestParam String keyword) {
        return questionService.searchQuestions(keyword);
    }

    @PutMapping("/{id}")
    public Question updateQuestion(@PathVariable Long id, @Valid @RequestBody QuestionRequest request) {
        return questionService.updateQuestion(id, request);
    }

    @DeleteMapping("/{id}")
    public Question deactivateQuestion(@PathVariable Long id) {
        return questionService.deactivateQuestion(id);
    }

    @PutMapping("/{id}/activate")
    public Question activateQuestion(@PathVariable Long id) {
        return questionService.activateQuestion(id);
    }

    @PutMapping("/{id}/approve")
    public Question approveQuestion(@PathVariable Long id) {
        return questionService.approveQuestion(id);
    }

    @PutMapping("/{id}/reject")
    public Question rejectQuestion(@PathVariable Long id) {
        return questionService.rejectQuestion(id);
    }

    @PutMapping("/{id}/resolve")
    public Question markResolved(@PathVariable Long id) {
        return questionService.markResolved(id);
    }
}

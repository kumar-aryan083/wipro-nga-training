package com.doconnect.answerservice.service;

import com.doconnect.answerservice.dto.AnswerRequest;
import com.doconnect.answerservice.entity.Answer;
import com.doconnect.answerservice.exception.ResourceNotFoundException;
import com.doconnect.answerservice.repository.AnswerRepository;
import com.doconnect.answerservice.client.QuestionClient;
import com.doconnect.answerservice.dto.QuestionResponse;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AnswerService {

    private final AnswerRepository answerRepository;
    private final QuestionClient questionClient;

    public AnswerService(AnswerRepository answerRepository, QuestionClient questionClient) {
        this.answerRepository = answerRepository;
        this.questionClient = questionClient;
    }

    public Answer createAnswer(AnswerRequest request) {
        Answer answer = new Answer();
        answer.setQuestionId(request.getQuestionId());
        answer.setUserId(request.getUserId());
        answer.setContent(request.getContent());
        answer.setApproved(false);
        answer.setActive(true);
        answer.setRejected(false);

        QuestionResponse question = questionClient.getQuestionById(request.getQuestionId());

        if (question == null || question.getId() == null) {
            throw new RuntimeException("Question does not exist");
        }

        if (!question.isApproved()) {
            throw new RuntimeException("Question not approved");
        }

        if (!question.isActive()) {
            throw new RuntimeException("Question inactive");
        }

        if (question.isResolved()) {
            throw new RuntimeException("Question already resolved");
        }

        return answerRepository.save(answer);
    }

    public List<Answer> getApprovedActiveAnswers() {
        return answerRepository.findByApprovedTrueAndActiveTrue();
    }

    public List<Answer> getAllAnswers() {
        return answerRepository.findAll();
    }

    public Answer getAnswerById(Long id) {
        Answer answer = findAnswerEntityById(id);

        if (isAdminRequest() || isVisibleToUsers(answer)) {
            return answer;
        }

        throw new ResourceNotFoundException("Answer not found with id: " + id);
    }

    public List<Answer> getApprovedAnswersByQuestionId(Long questionId) {
        return answerRepository.findByQuestionIdAndApprovedTrueAndActiveTrue(questionId);
    }

    public List<Answer> getAllAnswersByQuestionId(Long questionId) {
        return answerRepository.findByQuestionId(questionId);
    }

    public List<Answer> getAnswersByUserId(Long userId) {
        return answerRepository.findByUserId(userId)
                .stream()
                .filter(answer -> isAdminRequest() || isVisibleToUsers(answer))
                .toList();
    }

    public Answer updateAnswer(Long id, AnswerRequest request) {
        Answer answer = findAnswerEntityById(id);

        answer.setQuestionId(request.getQuestionId());
        answer.setUserId(request.getUserId());
        answer.setContent(request.getContent());

        return answerRepository.save(answer);
    }

    public Answer deactivateAnswer(Long id) {
        Answer answer = findAnswerEntityById(id);
        answer.setActive(false);

        return answerRepository.save(answer);
    }

    public Answer activateAnswer(Long id) {
        Answer answer = findAnswerEntityById(id);
        answer.setActive(true);

        return answerRepository.save(answer);
    }

    public Answer approveAnswer(Long id) {
        Answer answer = findAnswerEntityById(id);
        answer.setApproved(true);
        answer.setActive(true);
        answer.setRejected(false);

        return answerRepository.save(answer);
    }

    public Answer rejectAnswer(Long id) {
        Answer answer = findAnswerEntityById(id);
        answer.setApproved(false);
        answer.setRejected(true);

        return answerRepository.save(answer);
    }

    private Answer findAnswerEntityById(Long id) {
        return answerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Answer not found with id: " + id));
    }

    private boolean isVisibleToUsers(Answer answer) {
        return answer.isApproved() && answer.isActive() && !answer.isRejected();
    }

    private boolean isAdminRequest() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        return authentication != null && authentication.getAuthorities()
                .stream()
                .anyMatch(authority -> "ROLE_ADMIN".equals(authority.getAuthority()));
    }
}

package com.doconnect.questionservice.service;

import com.doconnect.questionservice.dto.QuestionRequest;
import com.doconnect.questionservice.entity.Question;
import com.doconnect.questionservice.exception.ResourceNotFoundException;
import com.doconnect.questionservice.repository.QuestionRepository;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class QuestionService {

    private final QuestionRepository questionRepository;

    public QuestionService(QuestionRepository questionRepository) {
        this.questionRepository = questionRepository;
    }

    public Question createQuestion(QuestionRequest request) {
        Question question = new Question();
        question.setTitle(request.getTitle());
        question.setDescription(request.getDescription());
        question.setTopic(request.getTopic());
        question.setUserId(request.getUserId());
        question.setApproved(false);
        question.setActive(true);
        question.setResolved(false);
        question.setRejected(false);

        return questionRepository.save(question);
    }

    public List<Question> getApprovedActiveQuestions() {
        return questionRepository.findByApprovedTrueAndActiveTrueAndResolvedFalse();
    }

    public List<Question> getAllQuestions() {
        return questionRepository.findAll();
    }

    public Question getQuestionById(Long id) {
        Question question = findQuestionEntityById(id);

        if (isAdminRequest() || isVisibleToUsers(question)) {
            return question;
        }

        throw new ResourceNotFoundException("Question not found with id: " + id);
    }

    public List<Question> searchQuestions(String keyword) {
        return questionRepository.findByTitleContainingIgnoreCaseOrDescriptionContainingIgnoreCaseOrTopicContainingIgnoreCase(
                keyword,
                keyword,
                keyword
        )
                .stream()
                .filter(this::isVisibleToUsers)
                .toList();
    }

    public Question updateQuestion(Long id, QuestionRequest request) {
        Question question = findQuestionEntityById(id);

        question.setTitle(request.getTitle());
        question.setDescription(request.getDescription());
        question.setTopic(request.getTopic());
        question.setUserId(request.getUserId());

        return questionRepository.save(question);
    }

    public Question deactivateQuestion(Long id) {
        Question question = findQuestionEntityById(id);
        question.setActive(false);

        return questionRepository.save(question);
    }

    public Question activateQuestion(Long id) {
        Question question = findQuestionEntityById(id);
        question.setActive(true);

        return questionRepository.save(question);
    }

    public Question approveQuestion(Long id) {
        Question question = findQuestionEntityById(id);
        question.setApproved(true);
        question.setActive(true);
        question.setRejected(false);

        return questionRepository.save(question);
    }

    public Question rejectQuestion(Long id) {
        Question question = findQuestionEntityById(id);
        question.setApproved(false);
        question.setRejected(true);

        return questionRepository.save(question);
    }

    public Question markResolved(Long id) {
        Question question = findQuestionEntityById(id);
        question.setResolved(true);

        return questionRepository.save(question);
    }

    private Question findQuestionEntityById(Long id) {
        return questionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Question not found with id: " + id));
    }

    private boolean isVisibleToUsers(Question question) {
        return question.isApproved() && question.isActive() && !question.isResolved() && !question.isRejected();
    }

    private boolean isAdminRequest() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        return authentication != null && authentication.getAuthorities()
                .stream()
                .anyMatch(authority -> "ROLE_ADMIN".equals(authority.getAuthority()));
    }
}

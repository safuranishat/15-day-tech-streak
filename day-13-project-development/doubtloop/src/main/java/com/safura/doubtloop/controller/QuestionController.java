package com.safura.doubtloop.controller;

import com.safura.doubtloop.dto.AuthResponse;
import com.safura.doubtloop.entity.Question;
import com.safura.doubtloop.entity.User;
import com.safura.doubtloop.repository.QuestionRepository;
import com.safura.doubtloop.repository.AnswerRepository;
import com.safura.doubtloop.repository.UserRepository;

import jakarta.servlet.http.HttpSession;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/questions")
public class QuestionController {

    private final QuestionRepository questionRepository;
    private final AnswerRepository answerRepository;
    private final UserRepository userRepository;

    public QuestionController(
            QuestionRepository questionRepository,
            AnswerRepository answerRepository,
            UserRepository userRepository) {
        this.questionRepository = questionRepository;
        this.answerRepository = answerRepository;
        this.userRepository = userRepository;
    }

    private User getLoggedInUser(HttpSession session) {
        AuthResponse loggedIn =
                (AuthResponse) session.getAttribute("loggedInUser");

        if (loggedIn == null) {
            throw new ResponseStatusException(
                    HttpStatus.UNAUTHORIZED, "Please log in first");
        }

        return userRepository.findById(loggedIn.getId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "User not found"));
    }

    private Question getOwnedQuestion(Long id, HttpSession session) {
        User user = getLoggedInUser(session);

        Question question = questionRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Question not found"));

        if (question.getUser() == null ||
                !question.getUser().getId().equals(user.getId())) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "You can only manage your own questions");
        }

        return question;
    }

    @PostMapping
    public Question postQuestion(
            @RequestBody Question question,
            HttpSession session) {

        User user = getLoggedInUser(session);
        question.setUser(user);
        return questionRepository.save(question);
    }

    @GetMapping
    public List<Question> getAllQuestions() {
        return questionRepository.findAll();
    }

    @GetMapping("/search")
    public List<Question> searchQuestions(@RequestParam String keyword) {
        return questionRepository
                .findByTitleContainingIgnoreCaseOrDescriptionContainingIgnoreCase(
                        keyword, keyword);
    }

    @GetMapping("/categories")
    public List<String> getCategories() {
        return questionRepository.findAll()
                .stream()
                .map(Question::getCategory)
                .filter(category -> category != null && !category.isBlank())
                .distinct()
                .toList();
    }

    @PutMapping("/{id}")
    public Question updateQuestion(
            @PathVariable Long id,
            @RequestBody Question updated,
            HttpSession session) {

        Question question = getOwnedQuestion(id, session);

        if (updated.getTitle() == null || updated.getTitle().isBlank()
                || updated.getDescription() == null
                || updated.getDescription().isBlank()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Title and description are required");
        }

        question.setTitle(updated.getTitle().trim());
        question.setDescription(updated.getDescription().trim());
        question.setCategory(updated.getCategory());

        return questionRepository.save(question);
    }

    @DeleteMapping("/{id}")
    public void deleteQuestion(
            @PathVariable Long id,
            HttpSession session) {

        Question question = getOwnedQuestion(id, session);

        answerRepository.deleteAll(
                answerRepository.findByQuestionId(id));

        questionRepository.delete(question);
    }

    @PutMapping("/{id}/solve")
    public Question markAsSolved(
            @PathVariable Long id,
            HttpSession session) {

        Question question = getOwnedQuestion(id, session);

        if (answerRepository.findByQuestionId(id).isEmpty()) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Cannot mark this question as solved without an answer.");
        }

        question.setSolved(true);
        return questionRepository.save(question);
    }
}

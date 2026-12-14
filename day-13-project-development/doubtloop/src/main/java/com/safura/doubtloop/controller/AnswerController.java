package com.safura.doubtloop.controller;

import com.safura.doubtloop.dto.AuthResponse;
import com.safura.doubtloop.entity.Answer;
import com.safura.doubtloop.entity.Question;
import com.safura.doubtloop.entity.User;
import com.safura.doubtloop.repository.AnswerRepository;
import com.safura.doubtloop.repository.QuestionRepository;
import com.safura.doubtloop.repository.UserRepository;
import com.safura.doubtloop.entity.AnswerVote;
import com.safura.doubtloop.repository.AnswerVoteRepository;

import jakarta.servlet.http.HttpSession;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/questions/{questionId}/answers")
public class AnswerController {

    private final AnswerRepository answerRepository;
    private final QuestionRepository questionRepository;
    private final UserRepository userRepository;
    private final AnswerVoteRepository answerVoteRepository;

    public AnswerController(
            AnswerRepository answerRepository,
            QuestionRepository questionRepository,
            UserRepository userRepository,
            AnswerVoteRepository answerVoteRepository) {
        this.answerRepository = answerRepository;
        this.questionRepository = questionRepository;
        this.userRepository = userRepository;
        this.answerVoteRepository = answerVoteRepository;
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

    private Answer getOwnedAnswer(
            Long questionId, Long answerId, HttpSession session) {

        User user = getLoggedInUser(session);

        Answer answer = answerRepository.findById(answerId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Answer not found"));

        if (!answer.getQuestion().getId().equals(questionId)) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Answer does not belong to this question");
        }

        if (answer.getUser() == null ||
                !answer.getUser().getId().equals(user.getId())) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN, "You can only manage your own answers");
        }

        return answer;
    }

    @PostMapping
    public Answer submitAnswer(
            @PathVariable Long questionId,
            @RequestBody Answer answer,
            HttpSession session) {

        User user = getLoggedInUser(session);

        Question question = questionRepository.findById(questionId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Question not found"));

        if (answer.getContent() == null || answer.getContent().isBlank()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Answer cannot be empty");
        }

        answer.setContent(answer.getContent().trim());
        answer.setQuestion(question);
        answer.setUser(user);
        answer.setAuthor(user.getName());

        return answerRepository.save(answer);
    }

    @GetMapping
    public List<Answer> getAnswers(@PathVariable Long questionId) {
        return answerRepository.findByQuestionId(questionId);
    }

    @PutMapping("/{answerId}")
    public Answer updateAnswer(
            @PathVariable Long questionId,
            @PathVariable Long answerId,
            @RequestBody Answer updatedAnswer,
            HttpSession session) {

        Answer existing = getOwnedAnswer(questionId, answerId, session);

        if (updatedAnswer.getContent() == null ||
                updatedAnswer.getContent().isBlank()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Answer cannot be empty");
        }

        existing.setContent(updatedAnswer.getContent().trim());
        return answerRepository.save(existing);
    }

    @DeleteMapping("/{answerId}")
    public void deleteAnswer(
            @PathVariable Long questionId,
            @PathVariable Long answerId,
            HttpSession session) {

        Answer answer = getOwnedAnswer(questionId, answerId, session);
        answerRepository.delete(answer);
    }
@PostMapping("/{answerId}/upvote")
public Answer upvoteAnswer(
        @PathVariable Long questionId,
        @PathVariable Long answerId,
        HttpSession session) {

    User user = getLoggedInUser(session);

    Answer answer = answerRepository.findById(answerId)
            .orElseThrow(() -> new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Answer not found"));

    if (!answer.getQuestion().getId().equals(questionId)) {
        throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST, "Answer does not belong to this question");
    }

    if (answerVoteRepository.existsByAnswerIdAndUserId(answerId, user.getId())) {
        throw new ResponseStatusException(
                HttpStatus.CONFLICT, "You have already upvoted this answer");
    }

    answerVoteRepository.save(new AnswerVote(answer, user));

    answer.incrementUpvotes();

    return answerRepository.save(answer);
}
}

package com.safura.doubtloop.controller;

import com.safura.doubtloop.dto.AuthResponse;
import com.safura.doubtloop.entity.User;
import com.safura.doubtloop.repository.UserRepository;
import com.safura.doubtloop.repository.QuestionRepository;
import com.safura.doubtloop.repository.AnswerRepository;

import jakarta.servlet.http.HttpSession;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.Map;

@RestController
@RequestMapping("/api/profile")
public class ProfileController {

    private final UserRepository userRepository;
    private final QuestionRepository questionRepository;
    private final AnswerRepository answerRepository;

    public ProfileController(
            UserRepository userRepository,
            QuestionRepository questionRepository,
            AnswerRepository answerRepository) {
        this.userRepository = userRepository;
        this.questionRepository = questionRepository;
        this.answerRepository = answerRepository;
    }

    @GetMapping
    public Map<String, Object> getProfile(HttpSession session) {

        AuthResponse loggedInUser =
                (AuthResponse) session.getAttribute("loggedInUser");

        if (loggedInUser == null) {
            throw new ResponseStatusException(
                    HttpStatus.UNAUTHORIZED, "Please log in");
        }

        User user = userRepository.findById(loggedInUser.getId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Student not found"));

        long questionCount = questionRepository.findAll()
                .stream()
                .filter(q -> q.getUser() != null
                        && q.getUser().getId().equals(user.getId()))
                .count();

        long answerCount = answerRepository.findByUserId(user.getId())
                .size();

        return Map.of(
                "id", user.getId(),
                "name", user.getName(),
                "email", user.getEmail(),
                "questionsPosted", questionCount,
                "answersContributed", answerCount
        );
    }
}

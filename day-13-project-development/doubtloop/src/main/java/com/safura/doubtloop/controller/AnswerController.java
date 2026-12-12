package com.safura.doubtloop.controller;

import com.safura.doubtloop.entity.Answer;
import com.safura.doubtloop.entity.Question;
import com.safura.doubtloop.repository.AnswerRepository;
import com.safura.doubtloop.repository.QuestionRepository;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/questions/{questionId}/answers")
@CrossOrigin(origins = "*")
public class AnswerController {

    private final AnswerRepository answerRepository;
    private final QuestionRepository questionRepository;

    public AnswerController(AnswerRepository answerRepository,
                            QuestionRepository questionRepository) {
        this.answerRepository = answerRepository;
        this.questionRepository = questionRepository;
    }

    @PostMapping
    public Answer submitAnswer(@PathVariable Long questionId,
                               @RequestBody Answer answer) {

        Question question = questionRepository.findById(questionId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Question not found"));

        answer.setQuestion(question);

        return answerRepository.save(answer);
    }

    @GetMapping
    public List<Answer> getAnswers(@PathVariable Long questionId) {
        return answerRepository.findByQuestionId(questionId);
    }
}

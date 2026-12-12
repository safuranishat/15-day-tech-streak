package com.safura.doubtloop.controller;

import com.safura.doubtloop.entity.Question;
import com.safura.doubtloop.repository.QuestionRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/questions")
@CrossOrigin(origins = "*")
public class QuestionController {

    private final QuestionRepository questionRepository;

    public QuestionController(QuestionRepository questionRepository) {
        this.questionRepository = questionRepository;
    }

    @PostMapping
    public Question postQuestion(@RequestBody Question question) {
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
@PutMapping("/{id}/solve")
public Question markAsSolved(@PathVariable Long id) {
    Question question = questionRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Question not found"));

    question.setSolved(true);

    return questionRepository.save(question);
}
}

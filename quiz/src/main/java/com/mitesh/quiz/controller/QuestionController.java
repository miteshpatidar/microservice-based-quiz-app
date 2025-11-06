package com.mitesh.quiz.controller;

import com.mitesh.quiz.model.Question;
import com.mitesh.quiz.service.QuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("question")
public class QuestionController {
    @Autowired
    private QuestionService questionService;


    @GetMapping("allquestion")
    public List<Question> allquestion() {
        return questionService.getAllQuestion();
    }

    @GetMapping("category/{category}")
    public List<Question> questionByCategory(@PathVariable String category){
        return questionService.getQuestionByCategory(category);
    }

    @PostMapping("addquestion")
    public String addQuestion(@RequestBody Question question){
        questionService.addQuestion(question);
        return "success";
    }
}

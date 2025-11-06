package com.mitesh.question_service.controller;

import com.mitesh.question_service.dao.Response;
import com.mitesh.question_service.dao.WrapperQuestion;
import com.mitesh.question_service.model.Question;
import com.mitesh.question_service.service.QuestionService;
import com.mitesh.question_service.service.QuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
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
    @PostMapping("generate")
    public ResponseEntity<List<Integer>> generateQuestionsForQuiz(@RequestParam String category, @RequestParam Integer noOfQuestions){
        return questionService.generateQuestionsForQuiz(category,noOfQuestions);
    }

    @PostMapping("getquestions")
    public ResponseEntity<List<WrapperQuestion>> getQuestionForQuiz(@RequestBody List<Integer> questionsid){
        return questionService.getQuestionForQuiz(questionsid);
    }

    @PostMapping("calculate")
    public ResponseEntity<Integer> calculateScore(@RequestBody List<Response> response){
        return questionService.calculateScore(response);
    }
}

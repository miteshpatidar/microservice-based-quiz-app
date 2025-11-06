package com.mitesh.quiz_service.controller;

import com.mitesh.quiz_service.dao.Response;
import com.mitesh.quiz_service.dao.WrapperQuestion;
import com.mitesh.quiz_service.service.QuizService;
import com.mitesh.quiz_service.dao.WrapperQuestion;
import com.mitesh.quiz_service.service.QuizService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("quiz")
public class QuizController {

    @Autowired
    private QuizService quizService;

    @PostMapping("create")
    public ResponseEntity<String> createQuiz(@RequestParam String category, @RequestParam("number") int numberOfQuestions,@RequestParam String title){
        return quizService.createQuiz(category,numberOfQuestions,title);
    }
    @GetMapping("getquiz/{id}")
    public ResponseEntity<List<WrapperQuestion>> getQuizQuestion(@PathVariable int id){
        return  quizService.getQuizQuestion(id);
    }
    @PostMapping("submit/{quizid}")
    public ResponseEntity<Integer> submitQuiz(@PathVariable int quizid,@RequestBody List<Response> responses){
        return quizService.submitQuiz(quizid,responses);
    }
}

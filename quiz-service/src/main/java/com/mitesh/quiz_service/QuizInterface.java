package com.mitesh.quiz_service;


import com.mitesh.quiz_service.dao.Response;
import com.mitesh.quiz_service.dao.WrapperQuestion;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@FeignClient("QUESTION-SERVICE")
public interface QuizInterface {
    @PostMapping("question/generate")
    public ResponseEntity<List<Integer>> generateQuestionsForQuiz(@RequestParam String category, @RequestParam Integer noOfQuestions);

    @PostMapping("question/getquestions")
    public ResponseEntity<List<WrapperQuestion>> getQuestionForQuiz(@RequestBody List<Integer> questionsid);

    @PostMapping("question/calculate")
    public ResponseEntity<Integer> calculateScore(@RequestBody List<Response> response);
}

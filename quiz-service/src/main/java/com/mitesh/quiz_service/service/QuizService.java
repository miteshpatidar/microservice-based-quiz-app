package com.mitesh.quiz_service.service;

import com.mitesh.quiz_service.QuizInterface;
import com.mitesh.quiz_service.dao.Response;
import com.mitesh.quiz_service.dao.WrapperQuestion;
import com.mitesh.quiz_service.model.Question;
import com.mitesh.quiz_service.model.Quiz;
//import com.mitesh.quiz_service.repository.QuestionRepository;
import com.mitesh.quiz_service.repository.QuizRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class QuizService {

    @Autowired
    private QuizRepository quizRepository;
    @Autowired
    private QuizInterface quizInterface;
    public ResponseEntity<String> createQuiz(String category, int numberOfQuestions, String title) {
        try {
            List<Integer> listOfQuestion=quizInterface.generateQuestionsForQuiz(category,numberOfQuestions).getBody();
            Quiz quiz = new Quiz();
            quiz.setTitle(title);
            quiz.setQuestionsId(listOfQuestion);
            quizRepository.save(quiz);
            return new ResponseEntity<>("Success", HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>("Failed",HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    public ResponseEntity<List<WrapperQuestion>> getQuizQuestion(int id) {
        try{
            Quiz quiz =  quizRepository.findById(id).get();
            List<Integer> questionsId = quiz.getQuestionsId();
            ResponseEntity<List<WrapperQuestion>> questionList = quizInterface.getQuestionForQuiz(questionsId);
            return questionList;
        } catch (Exception e) {
            e.printStackTrace();
            return new ResponseEntity<>(new ArrayList<>(),HttpStatus.NOT_FOUND);
        }
    }

    public ResponseEntity<Integer> submitQuiz(int quizid, List<Response> responses) {
        return quizInterface.calculateScore(responses);
    }
}

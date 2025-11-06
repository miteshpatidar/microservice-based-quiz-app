package com.mitesh.question_service.service;

import com.mitesh.question_service.dao.Response;
import com.mitesh.question_service.dao.WrapperQuestion;
import com.mitesh.question_service.model.Question;
import com.mitesh.question_service.repository.QuestionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class QuestionService {

    @Autowired
    private QuestionRepository questionRepository;
    public List<Question> getAllQuestion() {
        return questionRepository.findAll();
    }

    public List<Question> getQuestionByCategory(String category) {
        return  questionRepository.findByCategory(category);
    }

    public void addQuestion(Question question) {
        questionRepository.save(question);
    }

    public ResponseEntity<List<Integer>> generateQuestionsForQuiz(String category, Integer noOfQuestions) {
        List<Integer> list = questionRepository.getQuestionByCategory(category,noOfQuestions);
        return new ResponseEntity<>(list, HttpStatus.OK);
    }

    public ResponseEntity<Integer> calculateScore(List<Response> response) {
        int correct = 0;
        for(Response r:response){
            Question q = questionRepository.findById(r.getQuestionid()).get();
            if(r.getAnswer().equals(q.getRightAnswer())) correct++;
        }
        return new ResponseEntity<>(correct,HttpStatus.OK);
    }

    public ResponseEntity<List<WrapperQuestion>> getQuestionForQuiz(List<Integer> questionsid) {
        //List<Question> questionList= new ArrayList<>();
        List<WrapperQuestion> wrapperQuestionList = new ArrayList<>();
        for(Integer id:questionsid){
            Question q = questionRepository.findById(id).get();
            WrapperQuestion wrapperQuestion = new WrapperQuestion(q.getQuestionTitle(),q.getOption1(),q.getOption2(),q.getOption3(),q.getOption4());
            wrapperQuestionList.add(wrapperQuestion);
        }
        return new ResponseEntity<>(wrapperQuestionList,HttpStatus.OK);
    }
}

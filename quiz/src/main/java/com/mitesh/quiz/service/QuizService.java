package com.mitesh.quiz.service;

import com.mitesh.quiz.dao.Response;
import com.mitesh.quiz.dao.WrapperQuestion;
import com.mitesh.quiz.model.Question;
import com.mitesh.quiz.model.Quiz;
import com.mitesh.quiz.repository.QuestionRepository;
import com.mitesh.quiz.repository.QuestionRepository;
import com.mitesh.quiz.repository.QuizRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class QuizService {
    @Autowired
    private QuestionRepository questionRepository;
    @Autowired
    private QuizRepository quizRepository;
    public ResponseEntity<String> createQuiz(String category, int numberOfQuestions, String title) {
        try {
            List<Question> listOfQuestion=questionRepository.getQuestionByCategory(category,numberOfQuestions);
            Quiz quiz = new Quiz();
            quiz.setTitle(title);
            quiz.setQuestions(listOfQuestion);
            quizRepository.save(quiz);
            return new ResponseEntity<>("Success", HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>("Failed",HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    public ResponseEntity<List<WrapperQuestion>> getQuizQuestion(int id) {
        try{
            Optional<Quiz> quiz =  quizRepository.findById(id);
            List<WrapperQuestion> questionList=new ArrayList<>();
            List<Question> questions = quiz.get().getQuestions();
            for(Question q: questions){
                WrapperQuestion wrapperQuestion = new WrapperQuestion(q.getQuestionTitle(),q.getOption1(),q.getOption2(),q.getOption3(),q.getOption4());
                questionList.add(wrapperQuestion);
            }
            return new ResponseEntity<>(questionList,HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(new ArrayList<>(),HttpStatus.NOT_FOUND);
        }
    }

    public ResponseEntity<Integer> submitQuiz(int quizid, List<Response> responses) {
        Optional<Quiz> quiz = quizRepository.findById(quizid);
        if(quiz.isPresent()) {
            List<Question> questionList = quiz.get().getQuestions();
            int rightanswer=0;
            for(int i=0;i<questionList.size();i++){
                //System.out.println(responses.get(i))
                if(responses.get(i).getAnswer().equals(questionList.get(i).getRightAnswer())){
                    rightanswer++;
                }
            }
            return new ResponseEntity<>(rightanswer,HttpStatus.OK);
        }
        return new ResponseEntity<>(-1,HttpStatus.NOT_FOUND);
    }
}

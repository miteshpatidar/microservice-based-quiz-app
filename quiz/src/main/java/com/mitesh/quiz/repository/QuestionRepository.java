package com.mitesh.quiz.repository;

import com.mitesh.quiz.model.Question;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface QuestionRepository extends JpaRepository<Question,Integer> {
    List<Question> findByCategory(String category);

    @Query(value = "select * from question q where q.category=:category ORDER BY RAND() limit :numberOfQuestions",nativeQuery = true)
    List<Question> getQuestionByCategory(String category, int numberOfQuestions);
}

package com.mitesh.quiz.model;

import com.mitesh.quiz.dao.WrapperQuestion;
import jakarta.persistence.*;
import lombok.Data;
import lombok.Value;

import java.util.List;

@Entity
@Data
public class Quiz {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String title;
    @ManyToMany
    private List<Question> questions;
}

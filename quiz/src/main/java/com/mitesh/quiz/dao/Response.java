package com.mitesh.quiz.dao;

import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
@RequiredArgsConstructor
public class Response {
    private int questionid;
    private String answer;
}

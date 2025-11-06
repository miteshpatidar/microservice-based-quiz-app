package com.mitesh.quiz_service.dao;

import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
@RequiredArgsConstructor
public class Response {
    private int questionid;
    private String answer;
}

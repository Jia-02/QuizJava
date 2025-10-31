package com.example.quiz_1140818.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.quiz_1140818.request.CreateUpdateReq;
import com.example.quiz_1140818.response.BasicRes;
import com.example.quiz_1140818.service.QuizService;

import jakarta.validation.Valid;

@RestController
public class QuizController {
	
	@Autowired
	private QuizService quizService;
	
	@PostMapping(value = "quiz/create")
	public BasicRes create(@Valid @RequestBody CreateUpdateReq req) throws Exception {
		return quizService.create(req.getQuiz(),req.getQuestionVoList());
	}
	
}

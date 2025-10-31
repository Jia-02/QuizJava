package com.example.quiz_1140818.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.quiz_1140818.constants.QuestionType;
import com.example.quiz_1140818.constants.ResCodeMessage;
import com.example.quiz_1140818.dao.QuestionDao;
import com.example.quiz_1140818.dao.QuizDao;
import com.example.quiz_1140818.entity.Question;
import com.example.quiz_1140818.entity.Quiz;
import com.example.quiz_1140818.response.BasicRes;
import com.example.quiz_1140818.vo.Options;
import com.example.quiz_1140818.vo.QuestionVo;
import com.fasterxml.jackson.databind.ObjectMapper;

import jakarta.transaction.Transactional;

@Service
public class QuizService {

	@Autowired
	private QuizDao quizDao;

	@Autowired
	private QuestionDao questionDao;

	private ObjectMapper mapper = new ObjectMapper();

	@Transactional(rollbackOn = Exception.class)
	public BasicRes create(Quiz quiz, List<QuestionVo> questionVoList) throws Exception {
		try {
			BasicRes checkRes = checkQuestion(questionVoList);
			if (checkRes != null) {
				return checkRes;
			}
			if(quiz.getStartDate().isAfter(quiz.getEndDate())) {
				return new BasicRes(ResCodeMessage.QUIZ_DATE_ERROR.getCode(), //
						ResCodeMessage.QUIZ_DATE_ERROR.getMessage());
			}
			
			quizDao.create(quiz.getTitle(), quiz.getDescription(), quiz.getStartDate(), //
					quiz.getEndDate(), quiz.isPublish());
			int quizId = quizDao.selectMaxId();
			for (QuestionVo question : questionVoList) {
				List<Options> optionsList = question.getOptionsList();
				if (optionsList == null) {
					optionsList = new ArrayList<>();
				}
				String optionStr = mapper.writeValueAsString(question.getOptionsList());
				questionDao.create(quizId, question.getQuestionId() , question.getName(),//
						optionStr, question.getType(), question.isRequired());

			}
			return new BasicRes(ResCodeMessage.SUCCESS.getCode(), //
					ResCodeMessage.SUCCESS.getMessage());
		} catch (Exception e) {
			throw e;
		}

	}

	// 檢查question 的 type 以及選項
	private BasicRes checkQuestion(List<QuestionVo> questionVoList) {
		for (QuestionVo question : questionVoList) {
			// 排除type不是't','s','m'的情況
			if (!QuestionType.checkAllType(question.getType())) {
				return new BasicRes(ResCodeMessage.QUESTION_TYPE_ERROR.getCode(), //
						ResCodeMessage.QUESTION_TYPE_ERROR.getMessage());
			}
			// 針對type是't'進行處理
			if (question.getType().equalsIgnoreCase(QuestionType.TEXT.getType())) {
				// 檢查option是否有資料若有則回傳錯誤訊息QUESTION_TYPE_OPTIONS_MISMATCH
				if (!question.getOptionsList().isEmpty()) {
					return new BasicRes(ResCodeMessage.QUESTION_TYPE_OPTIONS_MISMATCH.getCode(), //
							ResCodeMessage.QUESTION_TYPE_OPTIONS_MISMATCH.getMessage());
				}
			}
			// 針對type是選擇題時進行處理
			if (!QuestionType.checkChoiceType(question.getType())) {
				// 檢查option內是否有資料若沒有資料則回傳錯誤訊息QUESTION_TYPE_OPTIONS_MISMATCH
				if (question.getOptionsList().isEmpty()) {
					return new BasicRes(ResCodeMessage.QUESTION_TYPE_OPTIONS_MISMATCH.getCode(), //
							ResCodeMessage.QUESTION_TYPE_OPTIONS_MISMATCH.getMessage());
				}
			}
		}
		return null;
	}

}

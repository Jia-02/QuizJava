package com.example.quiz_1140818.request;

import java.util.List;

import com.example.quiz_1140818.constants.ConstantsMessage;
import com.example.quiz_1140818.entity.Quiz;
import com.example.quiz_1140818.vo.QuestionVo;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

public class CreateUpdateReq {

	// 若Quiz類別中的屬性有進行驗證則須在宣告Quiz資料型態時加上Valid才會套用屬性驗證
	@Valid
	@NotNull(message = ConstantsMessage.QUIZ_ERROR)
	private Quiz quiz;

	@Valid
	@NotEmpty(message = ConstantsMessage.QUESTION_OPTIONS_ERROR)
	private List<QuestionVo> questionVoList;

	public Quiz getQuiz() {
		return quiz;
	}

	public void setQuiz(Quiz quiz) {
		this.quiz = quiz;
	}

	public List<QuestionVo> getQuestionVoList() {
		return questionVoList;
	}

	public void setQuestionVoList(List<QuestionVo> questionVoList) {
		this.questionVoList = questionVoList;
	}

}

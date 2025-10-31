package com.example.quiz_1140818.vo;

import java.util.List;

public class Answer {

	private List<Options> optionsList;

	private String textAnswer;

	private String radioAnswer;

	public List<Options> getOptionsList() {
		return optionsList;
	}

	public void setOptionsList(List<Options> optionsList) {
		this.optionsList = optionsList;
	}

	public String getTextAnswer() {
		return textAnswer;
	}

	public void setTextAnswer(String textAnswer) {
		this.textAnswer = textAnswer;
	}

	public String getRadioAnswer() {
		return radioAnswer;
	}

	public void setRadioAnswer(String radioAnswer) {
		this.radioAnswer = radioAnswer;
	}

}

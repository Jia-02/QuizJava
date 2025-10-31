package com.example.quiz_1140818.request;

import com.example.quiz_1140818.constants.ConstantsMessage;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public class BasicReq {

	/**
	 * 自動驗證account不能為null與全空白字串與空字串<br>
	 * message:value只能是常數若是變數需在前面加上final<br>
	 */
	@NotBlank(message = ConstantsMessage.PARAM_ACCOUNT_ERROR)
	@Pattern(regexp = "\\w{3,8}", message = ConstantsMessage.PARAM_ACCOUNT_ERROR)
	private String account;

	@NotBlank(message = ConstantsMessage.PARAM_PASSWORD_ERROR)
	@Pattern(regexp = "\\w{3,8}", message = ConstantsMessage.PARAM_PASSWORD_ERROR)
	private String password;

	public String getAccount() {
		return account;
	}

	public void setAccount(String account) {
		this.account = account;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

}

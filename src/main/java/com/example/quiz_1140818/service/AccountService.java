package com.example.quiz_1140818.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.quiz_1140818.constants.ResCodeMessage;
import com.example.quiz_1140818.dao.AccountDao;
import com.example.quiz_1140818.entity.Account;
import com.example.quiz_1140818.request.BasicReq;
import com.example.quiz_1140818.response.BasicRes;

@Service
public class AccountService {

	@Autowired
	private AccountDao accountDao;

	private BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

	public BasicRes addInfo(BasicReq req) {
		try {
			if (accountDao.getAccountCount(req.getAccount()) == 1) {
				return new BasicRes(ResCodeMessage.PARAM_ACCOUNT_EXIST.getCode(), //
						ResCodeMessage.PARAM_ACCOUNT_EXIST.getMessage());
			}
			accountDao.addInfo(req.getAccount(), encoder.encode(req.getPassword()));
			return new BasicRes(ResCodeMessage.SUCCESS.getCode(), //
					ResCodeMessage.SUCCESS.getMessage());
		} catch (Exception e) {
//			return new BasicRes(ResCodeMessage.ADD_INFO_FAILED.getCode(), //
//					ResCodeMessage.ADD_INFO_FAILED.getMessage());
			 throw e;
		}
	}

	public BasicRes login(BasicReq req) {

		Account account1 = accountDao.getInfo(req.getAccount());

		String acc = account1.getAccount();

		boolean exist = encoder.matches(req.getPassword(),account1.getPassword());

		if (acc == null) {
			return new BasicRes(ResCodeMessage.NOT_FOUND.getCode(), //
					ResCodeMessage.NOT_FOUND.getMessage());
		}

		if (!exist) {
			return new BasicRes(ResCodeMessage.PASSWORD_MISMATCH.getCode(), //
					ResCodeMessage.PASSWORD_MISMATCH.getMessage());
		}

		return new BasicRes(ResCodeMessage.SUCCESS.getCode(), //
				ResCodeMessage.SUCCESS.getMessage());
	}

}

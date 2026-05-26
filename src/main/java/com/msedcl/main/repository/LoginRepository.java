package com.msedcl.main.repository;

import java.util.ArrayList;
import java.util.List;

import org.springframework.context.annotation.DependsOn;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

import com.msedcl.main.domain.LoginDetails;

@Repository
public class LoginRepository {
	private List<LoginDetails> loginDetailslList = new ArrayList<>();

	public LoginRepository() {
		System.out.println("Default Constructor Called - Login Repository");
	}

	public boolean addNewUser(LoginDetails loginDetails) {
		return loginDetailslList.add(loginDetails);
	}

	public boolean validate(LoginDetails loginDetails) {
		boolean loginSuccess = false;
		for (LoginDetails loginDetailsObj : loginDetailslList) {
			if (loginDetailsObj.getLoginId().equals(loginDetails.getLoginId())
					&& loginDetailsObj.getPassword().equals(loginDetails.getPassword())) {
				loginSuccess = true;
				break;
			}
		}
		return loginSuccess;
	}

}

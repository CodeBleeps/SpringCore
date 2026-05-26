package com.msedcl.main.service;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import com.msedcl.main.domain.LoginDetails;
import com.msedcl.main.repository.LoginRepository;

@Service
//@Scope(scopeName = "prototype") 	// Object is created only on demand. Multiple objects can created.
@Scope(scopeName = "singleton")	//Its a default Scope. No need to mention explicitly. Only one object is created at Factory level
public class LoginService {
	
	//@Autowired //Default Injection
	private LoginRepository loginRepository;
	
//	public LoginService() {
//		System.out.println("Default Constructor Called - Login Service");
//	}

	//@Autowired //Constructor Injection
	//If @Autowired is not specified then Spring goes for Constructor Injection
	public LoginService(LoginRepository loginRepository) {
		super();
		this.loginRepository = loginRepository;
		System.out.println("Overload Constructor Called - Login Service");
	}

	public LoginRepository getLoginRepository() {
		System.out.println("getLoginRepository Called");
		return loginRepository;
	}

	//@Autowired //Setter Injection
	public void setLoginRepository(LoginRepository loginRepository) {
		System.out.println("setLoginRepository Called");
		this.loginRepository = loginRepository;
	}


	public boolean addNewUser(LoginDetails loginDetails ) {
		return loginRepository.addNewUser(loginDetails);
	}
	
	public boolean validate(LoginDetails loginDetails ) {
		return loginRepository.validate(loginDetails);
	}

}

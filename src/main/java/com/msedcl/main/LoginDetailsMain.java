package com.msedcl.main;

import java.util.Scanner;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.msedcl.main.domain.LoginDetails;
import com.msedcl.main.service.LoginService;

public class LoginDetailsMain {
	public static void main(String[] args) {
		
		// LoginService loginService = new LoginService();
		// Spring Container
		AnnotationConfigApplicationContext applicationContext = new AnnotationConfigApplicationContext(
				"com.msedcl.main");
		System.out.println("--------------------------");
		LoginService loginService = applicationContext.getBean(LoginService.class);

		boolean status;
		// 1. Add 3 users into database
		LoginDetails user1 = new LoginDetails("ADMIN", "Admin@123");
		LoginDetails user2 = new LoginDetails("USER", "User@123");
		LoginDetails user3 = new LoginDetails("POWERUSER", "PowerUser@123");

		System.out.println("Adding First User");
		status = loginService.addNewUser(user1);
		System.out.println("Status = " + status);
		System.out.println();
		System.out.println("Adding Second User");
		status = loginService.addNewUser(user2);
		System.out.println("Status = " + status);
		System.out.println();
		System.out.println("Adding Third User");
		status = loginService.addNewUser(user3);
		System.out.println("Status = " + status);
		System.out.println();

		// 2. Validate only single user
		LoginDetails loginDetails;
		String username, password;

		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter Username : ");
		username = scanner.next();
		System.out.println("Enter Password : ");
		password = scanner.next();

		loginDetails = new LoginDetails(username, password);
		
		if (loginService.validate(loginDetails)) {
			System.out.println("Login Success.");
		} else
			System.out.println("Login Failed.");
		applicationContext.close();
		scanner.close();
	}

}

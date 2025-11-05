package com.carmanagementsys;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Scanner;

//Login module
class Login {
	private String loginNum;
	private String loginPassword;
	private ArrayList<String> usersList=new ArrayList<>();
	
	public String getLoginNum() {
		return loginNum;
	}

//	public void setLoginNum(int loginNum) {
//		this.loginNum = loginNum;
//	}
	public String getLoginPassword() {
		return loginPassword;
	}

//	public void setLoginPassword(String loginPassword) {
//		this.loginPassword = loginPassword;
//	}
	Scanner sc = new Scanner(System.in);

	public void loginPage(SignUp signup) { // passing same signUp object which have use details
		System.err.println("\n====Login Page====");
		System.out.print("Enter Number : ");
		loginNum = sc.next();
//		sc.nextLine();
		
		System.out.print("Enter Password : ");
		loginPassword = sc.next();

		String numberCheck = signup.getNumber();
		String passwordCheck = signup.getPassWord();

		if (loginNum .equals(numberCheck) && loginPassword.equals(passwordCheck)) {
			System.out.println("🎉 Login complete Welcome Back " + signup.getName() + " 🎊");
			
			//Collecting current time and Date for this User
			LocalDateTime now=LocalDateTime.now();
			DateTimeFormatter formatter=DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
			String formattedDateTime=now.format(formatter);
			
			//Getting User Details
			String userDetails="👤 Name: "+signup.getName()+" | 📞 Number: "+loginNum+" | 🔑 Password: "+loginPassword+" | 📅 Date & Time: "+formattedDateTime;
			
			//adding to the USerlist
			usersList.add(userDetails);
		} else {
			System.err.println("❌ Invalid Number Or Password ! Try Again");
			loginPage(signup);
		}
		
	}
	
	public void getUserList() {
		System.err.println("\n======Logged User=====");
		if(usersList.isEmpty()) {
			System.out.println("No User Logged In Yet");
		}else {
			for (String users : usersList) {
				System.out.println(users);
			}
		}
	}
}
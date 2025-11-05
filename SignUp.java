package com.carmanagementsys;

import java.util.Random;
import java.util.Scanner;

//SignUp Page
public class SignUp {
	private String number;
	private String passWord;
	private String name;

	public String getPassWord() {
		return passWord;
	}

	public String getNumber() {
		return number;
	}

	public String getName() {
		return name;
	}

	public void signUp() {
		Scanner sc = new Scanner(System.in);
		System.err.println("===== Sign Up =====");

		System.out.print("Enter Your Name: ");
		this.name = sc.next();

		System.out.print("Enter Your Number: ");
		this.number = sc.next();

		Random random = new Random();
		int OTP = random.nextInt(1000,10000);
		System.err.println("Your OTP is: " + OTP);

		System.out.print("Enter OTP to confirm: ");
		int confirmOtp = sc.nextInt();

		if (confirmOtp == OTP) {
			System.out.println("✅ OTP Verified Successfully!");
			password(); // call password method here
		} else {
			System.err.println("❌ Incorrect OTP! Please try again.");
			signUp(); // retry
		}
	}

	// Define password method outside signUp()
	// Password Method
	public void password() {
		// Object for Login
//		Login login =new Login();
		Scanner sc = new Scanner(System.in);
		System.out.println("Set your password Strong: ");
		this.passWord = sc.next();
		int c = 0;
		boolean status = false;
		for (int i = 0; i < passWord.length(); i++) {
			char strong = passWord.charAt(i);
			for (int j = i; j < passWord.length(); j++) {
				if (strong >= 'A' && strong <= 'Z' && passWord.length()>=8) {
					status = true;
					c++;
					break;
				}
				if (strong >= '0' && strong <= '9') {
					status = true;
					c++;
					break;
				}
				if (strong >= 33 && strong <= 64) {
					status = true;
					c++;
					break;
				}
			}

		}
		if (c >= 3) {
			System.out.println("🎉" + " Registration Complete! Welcome, " + name + "!");
//			System.err.println("\nLogin Re-Enter Number And Password");
//			login.loginPage();

		} else {
			System.err.println(
					"Your Password is not strong password -> must contains a one upperCase, one digit, one special character and More than 7 char");
			password();
		}
		
	}
}

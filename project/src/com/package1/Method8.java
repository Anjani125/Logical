package com.package1;

import java.util.Scanner;

public class Method8 {
	static double Amount;
	static double accountno = 0;
	static Scanner sc = new Scanner(System.in);

	void createAccount() {
		double age;
		System.out.println("Enter the name of the user: ");
		String name = sc.nextLine();
		System.out.println("Enter the age of the user: ");
		age = sc.nextDouble();
		if (age < 1) {
			System.out.println("Invalid age");
			return;

		} else {

			sc.nextLine();
			System.out.println("Enter the user gender: ");
			String Gender = sc.nextLine();
			System.out.println("Enter the user occupation: ");
			String occupation = sc.nextLine();
			System.out.println("Enter the user nationality: ");
			String nationality = sc.nextLine();
			System.out.println("Enter the minimum amount of 500 to create an account: ");
			double tempAmount = sc.nextDouble();
			if (tempAmount < 500) {
				System.out.println(
						"Insufficient balance!! \n You have entered less than minimum balance your account is not created");
			} else {
				Amount = tempAmount;
				System.out.println("Your Account is created");
				System.out.println("Your account no is " + ++accountno);
			}
		}

	}
	void deposit() {
		System.out.println("Enter the amount u want to deposit: ");
		double dep = sc.nextDouble();
		Amount= Amount + dep;
	}
	void withdraw() {
		System.out.println("Enter the amount u want to deposit: ");
		double wit = sc.nextDouble();
		Amount= Amount - wit;
	}

	void checkbalance() {
		System.out.println("Enter your Account no: ");
		if (sc.nextDouble() > 0) {
			System.out.println("Your Amount is : " + Amount);

		} else {
			System.out.println("Invalid Account no");
		}

	}

	public static void main(String[] args) {

		Method8 m1 = new Method8();
		m1.createAccount();
		m1.deposit();
		m1.withdraw();
		m1.checkbalance();
		
	}

}

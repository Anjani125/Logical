package com.package1;

import java.util.Scanner;

public class Bank {
	double Initial_Amount;

	void deposit(double b) {
		if (b < 0) {
			System.out.println("Insufficient balance!");
			return;
		} else {
			double add = Initial_Amount + b;
			System.out.println("The deposited money :" + b);
			transaction(add);

		}
	}

	void withdraw(double b) {
		if (b < 0) {
			System.out.println("Insufficient balance!");
			return;
		} else {
			double sub = Initial_Amount - b;
			System.out.println("The withdrawn money :" + b);
			transaction(sub);

		}
	}

	void transaction(double add) {
		System.out.println("The initial balance is: " + Initial_Amount);
		Initial_Amount = add;
		System.out.println("Total amount:" + Initial_Amount);

	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the intial amount that the user has: ");
		Bank b1 = new Bank();
		b1.Initial_Amount = sc.nextDouble();
		System.out.println("Enter the deposit amount that the user has: ");
		b1.deposit(sc.nextDouble());
		System.out.println("Enter the withdraw amount that the user has: ");
		b1.withdraw(sc.nextDouble());

	}

}

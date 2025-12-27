package com.package1;
import java.util.Scanner;
public class Account {
	Scanner sc = new Scanner(System.in);
	double balance = 5000;
	void deposit() {
		System.out.println("Enter the deposited amount");
        double dep =sc.nextDouble();
		if(dep<0) {
			System.out.println("Insufficient balance");
		}
		else {
			balance = balance+dep;
		}
		checkbalance(balance);
		
	}
	void withdraw() {
		
		System.out.println("Enter the withdrawal amount");
         double d =sc.nextDouble();
		if(d>balance &d<0) {
			System.out.println("Insufficient balance");
		}	
		else {
			balance = balance-d;
		}
		checkbalance(balance);
	}
	void checkbalance(double amount) {
		System.out.println("The amount is:"+balance );
		
	}

	public static void main(String[] args) {
		Account a1= new Account();
		
		a1.deposit();
		a1.withdraw();
		a1.withdraw();
		a1.deposit();
		
		
		
		
	}

}

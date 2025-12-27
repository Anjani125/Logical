package com.package1;
import java.util.Scanner;
public class Method2 {
	Scanner sc = new Scanner(System.in);
	double salaryInfo() {
		double salary;
		System.out.println("Enter the input1:"); 
		salary =sc.nextDouble();
		return salary;
	}
	double bonusInfo() {
		double bonus;
		System.out.println("Enter the input2:"); 
		bonus =sc.nextDouble();
		return bonus;
	}
	public static void main(String[] args) {
		
		Method2 m1 =new Method2();
		 
		 System.out.println("Enter the input3:");
		 double a1 =m1.sc.nextDouble();
		 double a =m1.salaryInfo();
		 double b =m1.salaryInfo();
		 
		 System.out.println(a+" "+b);

	}

}

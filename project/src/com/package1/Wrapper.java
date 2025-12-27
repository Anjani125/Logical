package com.package1;

import java.util.Scanner;

public class Wrapper {
	static int a = 5;
	{
		System.out.println(a);
	}

	void anu() {
		System.out.println(a);
	}

	Wrapper(int a) {
		this.a = a;

	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter value");
		int c = sc.nextInt();
		sc.nextLine();
		System.out.println("enter string");
		String d = sc.nextLine();
		
		System.out.println(c);
		System.out.println(d);

//		Method2 m = new Method2(2);
//		m.anu();

	}

}

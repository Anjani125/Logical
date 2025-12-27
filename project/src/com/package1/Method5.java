package com.package1;
import java.util.Scanner;
public class Method5 {
	Scanner sc = new Scanner(System.in);
	
	char method( int a) {
		 return (char)a;
	}
    int method(char a) {
    	return a;
    	
    }
    int method2() {
        System.out.println("Enter an Character value:");
        int a = sc.next().charAt(0);
        sc.nextLine();
        return a;
    }

	public static void main(String[] args) {
		Method5 m = new Method5();
		System.out.println("Enter an integer value: ");
		char a =(char)m.sc.nextInt();
		m.sc.nextLine();
		System.out.println("Enter an character value: ");
		int a1= m.sc.next().charAt(0);
		System.out.println(a);
		System.out.println(a1);
		 int a2=m.method2();
		 System.out.println(a2);
	}

}

package com.package1;
import java.util.Scanner;
public class Block {

	public static void main(String[] args) {
        System.out.println("Main method started");
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the marks");
        int a = sc.nextInt();
        System.out.println("Enter the attendance percentage: ");
        int b = sc.nextInt();
        boolean b1 =(a>=40? true:false) & ( b>= 70? true:false);
        if(b1)
        System.out.println("Your are eligible for the scolarship");
        else 
        	System.out.println("Sorry you are not eligible for the scolarship");
	
	
	
		
	}

}

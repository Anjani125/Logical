package com.package1;
import java.util.Scanner;

public class Book {
	int a;
	int b = a;

	static Scanner sc = new Scanner(System.in);
	
	String title;
	String author;
	int price;
     Book(){
    	 System.out.println(title + " "+ author +" "+ price);
    	 title= "Mysterious World";
    	 author= "Steven";
    	 price= 1500;
     }
     Book(String title, String author){
    	 System.out.println( this.title + " "+ this.author +" "+ price);
    	 this.title= title;
    	 this.author= author;
    	 this.price= price;
     }
     Book(String title, int price,String author){
    	 System.out.println( this.title + " "+ this.author +" "+ this.price);
    	 this.title= title;
    	 this.author= author;
    	 this.price= price;
    	 
     }
	void bookdetails() {

		System.out.println(title +" "+ author+" "+ price);
	}
	public static void main(String[] args) {
	
		System.out.println( );
//		Book c = new Book(sc.nextLine(),Integer.parseInt(sc.nextLine()),sc.nextLine());
//	    c.bookdetails();
		System.out.println( "************************************");
//		int a= (20>100)?20:30>20?10:80;
//		System.out.println( a);
		int a= 5;
		System.out.println(a++ - --a + --a + a--);
	}

}

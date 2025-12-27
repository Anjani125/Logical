package com.package1;
import java.util.Scanner;

public class Emp {
	 static Scanner sc = new Scanner(System.in);
	int id ;String name="Anu"; int sal;
	 Emp(int id , int sal){
   	  this.id = id;
 
   	  this.sal= sal;  
     }
          Emp(int id ,String name, int sal){
        	  this.id = id;
        	  this.name= name;
        	  this.sal= sal;  
        	  display(); 
          }
         void display() {
        	 System.out.println(id);
         }
	public static void main(String[] args) {
		
		Emp e1 = new Emp(7,"Anju",9000);
		
		
			
		

	}

}

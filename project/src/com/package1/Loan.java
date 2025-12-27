package com.package1;

public class Loan { 
	String companyname ="XYZ";
	double insurance = 500;
	double amount= 1500;
	void welcome() {
		System.out.println("Welcome to "+companyname );	
	}
	
	double dailyrate() {
	return  amount;
	}
    double insurance() {
    	
    	return insurance;
    }
    double  baseamount(double days) {
          return  dailyrate()*days;
    	
    }
    double totalamount(double d) {
    	    
    	return baseamount(d)+insurance();   
    }
	public static void main(String[] args) {
		Loan l = new Loan();
		l.welcome();
		double a=l.totalamount(12);
		System.out.println("The total amount is : "+a); 
		
	}

}

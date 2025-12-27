package com.package1;
public class Prac2 {
	int accno;
	String customername;
	double balance;
	Prac2(){
		this.accno = 1;
		this.customername= "Anjali";
		this.balance= 500;
		
	}
	Prac2(int accno){
		this();
		this.accno = accno;
		
	}
Prac2(int accno,String customername){
		this(accno);
		this.customername= customername;
	}
Prac2(int accno,String customername,double balance){
	this(accno,customername);
	this.balance= balance;
} 
 void show() {
	System.out.println(accno+" "+ customername+" "+balance);
}

	public static void main(String[] args) {
		Prac2 p = new Prac2(4,"anju",9000);
		p.show();

	}

}

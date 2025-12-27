package com.package1;
class P1{
	String name;
	P1(String name){
		this.name = name;
		
	}
	

	public static void main(String[] args) {
		
	}
}

public class C1  extends P1{
	int id;
	int salary;
	C1(int id,int salary,String name){
		super(name);
		this.id = id;
		this.salary= salary;
		
		
		
	}
	void show() {
		System.out.println(id+ " "+salary+" "+name);
	}

	public static void main(String[] args) {
		C1 c  = new C1(1,10000,"Anjani");
		c.show();
		
	}

}

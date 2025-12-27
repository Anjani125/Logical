package com.package1;

public class Copy {
	int id ;
	String name;
	int age;
	String course;
	Copy(){
		this(1,"Anjani");
	}
	Copy(int id,String name){
		  this(id,name,18,"jfs");
	}
	Copy(int id,String name,int age,String course){
		this.id= id;
		this.name= name;
		this.age= age;
		this.course= course;
	}
	Copy(Copy c){
		this(c.id,c.name,c.age,c.course);
	}
	void show() {
		System.out.println(id+" "+name+" "+age+" "+ course);
	}
	public static void main(String[] args) {
		Copy c1= new Copy();
		c1.show();
		Copy c= new Copy(2, "sheema");
		c.show();
		Copy c2 = new Copy(c);
		c2.show();
		
	}
	

}

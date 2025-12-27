package com.package1;

public class Student {
	int id;
	 String name;
	 String branch;
	 Student(){
		 this(0);
	 }
	 Student(int id){

		 this(id,"unknown");
	 }
	 Student(int id, String name){
		 this(id,name,"unknown");
	 }
	 Student(int id, String name, String branch){
		 this.id= id;
		 this.name= name;
		 this.branch= branch;
	 }
	 Student(Student s){
		this(s.id,s.name,s.branch);
		this.id= s.id+1;
		this.name= "Anu";
	 }
	 void show() {
		 System.out.println( id +" "+ name+ " "+ branch);
	 }
	public static void main(String[] args) {
		Student s =  new Student(2,"Anjani","ece");
		s.show();
		Student s1 = new Student(s);
		s1.show();
		

	}

}

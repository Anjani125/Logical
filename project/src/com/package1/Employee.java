package com.package1;
class Person{
	int id;
	String name;
	int age;
	Person(){
		this(1);
	}
	Person(int id){
		System.out.println("hi");
		this(id,"Anju");
		
	}
	Person(int id, String name){
		this(id,name,1);
		
	}
	Person(int id, String name, int age){
		this.id = id;
		this.name= name;
		this.age= age;
		
	}
	void show() {
		System.out.println( id+" "+ name+" "+ age);
	}
	public static void main (String[] args) {
		
		
	}
}

 class Employee  extends Person{
     int id ;
     String empname;
     int salary;
	 Employee(){
		 this(0);
	 }
	 Employee(int id){
	
		 this(id,"Unknown");
		 
	 }
	 Employee(int id,String name){
		 this(id,name,000);
	 }
	 Employee(int id,String name,int salary){
		
		 ((Person)this).id = id;
		 this.empname= name;
		 this.salary= salary;
	 }
	 void show () {
		 System.out.println(id + " "+ empname+" "+ salary);
		 System.out.println(super.id+" " + super.name+" "+ age);
	 }
	public static void main(String[] args) {
		
         Employee e = new Employee();
         e.show();
	}

}

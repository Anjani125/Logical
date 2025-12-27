package com.package1;

class Task1 {
	int id ;
	String name;
	int age;
	Task1(){
//		this();
		System.out.println("hi1");}
		Task1(int a){
//			this();
			System.out.println("hi1");
		
		
	}
}
public class Task extends Task1{
	int id ;
	String name;
	  int age;
	Task(){
		 age = 7;
		
		System.out.println("hi");
		
		
	}
//	Task(int id){
//	  
////		this(id,"Anju");
//		
//		
//		
//		
//}
//////	Task(int id,String name){
//		this(id,name,22);
//		}
////	Task(int id,String name,int age){
////		
////		this.id= id;
////		this.name= name;
////		this.age= age;
//		
////	}
////	void show() {
////		System.out.println("id = "+id +"    name =  "+name+"   age = "+ age);
//}
//
   public static  void main(String[] args) {
   	 Task t = new Task();
   	 t.age=9;
    	 
	 
	}

}

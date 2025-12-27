package com.package1;

public class ObjectCount {
	 static int count = 0;
	 ObjectCount(){
		 
	count++;
	System.out.println(count);
	}
	public static void main(String[] args) {
		ObjectCount o1 = new ObjectCount();
		
		ObjectCount o2 = new ObjectCount();
		ObjectCount o3 = new ObjectCount();
		ObjectCount o4 = new ObjectCount();

	}

}

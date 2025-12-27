package com.package1;

public class Constr {
	
	int a=1 ;
	int b=2;
	int c=3;
	{
		System.out.println(a);
		System.out.println(b);
		System.out.println(c);
	}
	
Constr(){
	a= 1;
	b=2;
	c=3;
	
}
Constr(int a){

	this.a=a;
	
	
}
Constr(int a,int b){

	this.b=b;
	
}
 Constr(int a,int b,int c){
	this( a, b);
	this.c=c;
	
}
	public static void main(String[] args) {
	
		Constr c = new Constr();
		c.show();

	}
	void show() {
		System.out.println(a);
		System.out.println(b);
		System.out.println(c);
	}

}

package com.package1;



public  class Hello {
    int x ; // field initializer
    Hello() {
  
          
        System.out.println("child "+x);
       
        
    
    }
    void mIN() {
    	x=9;
    	return;
    
    }
    
public static void main(String[] args) {
	new Hello();
	for(int i=0;i<5;i++) {
		System.out.println(i);
		if(i==3) {
			return;
		}
	}
	
	System.out.println("main1");
//	try {
//		return;
//	}
//	catch(Exception e) {
//		System.out.println("hi");
//	}
//	System.out.println("main1");
//	if (1==1) {
//		return;
//	}
	
	System.out.println("main9");

}
}




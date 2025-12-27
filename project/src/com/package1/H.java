package com.package1;


	public class H {
		int accno;
		String customername;
		double balance;                         
		H(){
			this(1);
			
		}
		H(int accno){
			this(accno,"Anjani");
			
			
		}
	H(int accno,String customername){
		this(accno,customername,6000);
		
		}
	H(int accno,String customername,double balance){
		this.accno = accno;
		this.customername= customername;
		this.balance= balance;
	} 
	 void show() {
		System.out.println(accno+" "+ customername+" "+balance);
	}

		public static void main(String[] args) {
			H p = new H(2,"anju",9000);
			p.show();

		}

	}





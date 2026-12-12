package com.mukundagroup.lambda;

@FunctionalInterface
 interface Show 
   {
     public	void display(String msg);
   }
 
  class SmsDisplay implements Show{
	 public	void display(String msg)
	 {
		 System.out.println(" Message is from "+msg);
	 }
 }

public class LambdaExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Show obj = new Show() {
			 public	void display(String msg)
			 {
				 System.out.println(" Message is from anaoumous - "+msg);
			 }
		};	
		
		obj.display("Mobile SMS");
		
		Show Lamdaobj = (String msg)-> System.out.println(" Message is  - "+msg);
			 
		Lamdaobj.display("Lambda SMS");
		};				
	}


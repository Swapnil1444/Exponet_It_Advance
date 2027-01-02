package com.funcationInterface;

public class demo {

	public static void main(String[] args) {
		
		//anonymation class 
		Test t=new Test() {
			
			@Override
			public void show() {
				
				System.out.println("anonymatio method show");
				
			}
		};
		t.show();
		t.m1();
		
		Test t1 = ()->{
			System.out.println("lamdaexprtion show method ");
		};
		t1.show();
		t1.m1();
		
		test1 t3= (m1,m2)->{
			return  m1+m2;
		};
		
	System.out.println(	t3.add(20, 30));
		
		
		
	}
	
}

package com.funcationInterface;

@FunctionalInterface
public interface Test {

	void show();
	
	
	default void m1() {
		System.out.println("m1 method ");
	}
	
//	void show1(int a,int b);
	
}

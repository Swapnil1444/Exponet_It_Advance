package com.AnonymousInnerClass;

public class Demo {
	
	public static void main(String[] args) {
		
		Car car = new Car() {
			
			@Override
			public void show() {
			System.out.println("show method ");
				
			}
		};
		
		car.show();
	}

}

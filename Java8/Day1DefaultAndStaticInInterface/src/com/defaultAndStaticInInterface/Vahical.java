package com.defaultAndStaticInInterface;

public interface Vahical {
	
	 void start();
	 default void stop() {
		System.out.println("Stop Vahical");
	}
	
	 static void show() {
		 System.out.println("show on vahical");
	 }
	 
	public static void main(String[] args) {
		
		System.out.println("Main Method Vahical");
	}

}

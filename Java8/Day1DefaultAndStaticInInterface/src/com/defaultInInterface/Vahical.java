package com.defaultInInterface;

public interface Vahical {
	
	void start();
	default void stop() {
		System.out.println("Stop Vahical");
	}
	
	public static void main(String[] args) {
		
		System.out.println("Main Method Vahical");
	}

}

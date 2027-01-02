package com.defaultInInterface;

public class Demo implements  Vahical{
	public static void main(String[] args) {
		System.out.println("hello");
		
		Vahical v=new Demo();
		v.start();
		v.stop();
		
		Vahical.main(args);
	}

	@Override
	public void start() {
		System.out.println("Start vahical");
		
	}
	
	public void stop() {

		System.out.println("demo stop");
	}
	
}



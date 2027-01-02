package com.defaultAndStaticInInterface;

public class Demo implements  Vahical ,I1,I2{
	public static void main(String[] args) {
		System.out.println("hello");
		
		Vahical v=new Demo();
		v.start();
		v.stop();
		
		
		Vahical.main(args);
		//Vahical.show();
		Demo d=new Demo();
		d.show();
		
	}

	@Override
	public void start() {
		System.out.println("Start vahical");
		
	}
	
	public void stop() {

		System.out.println("demo stop");
	}

	@Override
	public void show() {
		
		I1.super.show();
	}
	
}



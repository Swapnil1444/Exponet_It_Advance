package com.defaultAndStaticInInterface;

public interface I1 {
	
	default void show() {
		System.out.println("show on I1");
	}

}

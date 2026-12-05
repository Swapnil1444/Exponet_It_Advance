package com;

import java.util.Iterator;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringBootActuatorApplication {

	public static void main(String[] args) {
		// SpringApplication.run(SpringBootActuatorApplication.class, args);

		// revesWold("Swapnil Supekar");
		
		printNoOfChar("ABC");
	}

	private static void printNoOfChar(String string) {
//		char ch=97;
//		//System.out.println(ch);
		string= string.toLowerCase();
		char chArr[]= string.toCharArray();
		for(char cha :chArr) {
			System.out.println(cha-96);
		}
		
	}

	public static void revesWold(String value) {

		String[] str = value.split(" ");
		String[] reStrings = null;

		for (String string : str) {
			System.out.println(revers(string));

		}

		StringBuilder stringBuilder = new StringBuilder();

	}

	public static StringBuilder revers(String vString) {
          
		StringBuilder stringBuilder=new StringBuilder();
		char ch[]=vString.toCharArray();
		for (int i = vString.length()-1; i > 0; i--) {
		 stringBuilder.append(ch[i]);	
		}
		return stringBuilder;
	}
	
	
	
}

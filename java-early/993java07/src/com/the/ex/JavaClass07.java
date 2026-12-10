package com.the.ex;

public class JavaClass07 {
	public static int globalCounter=0;
	public static final int MY_COUNT=0;
	
	public static void main(String[] args) {
		JavaClass07.globalCounter=10;
		//JavaClass07.MY_COUNT=20;
		
		int localCounter = 20;
		
		System.out.println(JavaClass07.globalCounter+localCounter);
		
		
		
		
		
		
	}

}

package com.the.ex;

public class JavaClass03 {

	public static void main(String[] args) {
		String str = String.format("안녕 %s 내 나이는 %d살이야 내키는 %.1f야", "반가워",12,172.1);
		System.out.println(str);
		
		System.out.println(String.format("%f", 3.141592));
		System.out.println(String.format("%+f", 3.141592));
		System.out.println(String.format(":%10f:", 3.141592)); // : : 넣으면 어디서 시작해서 어디서 끝나는지 인식하기 쉬움
		System.out.println(String.format(":%-10f:", 3.141592));
		System.out.println(String.format(":%10.3f:", 3.141592));
		System.out.println(String.format("%%f"));
		
	}

}

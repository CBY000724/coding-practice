package com.the.ex;

public class StringFormatPrac {

	public static void main(String[] args) {
//		String str1 = "홍길동";
//		String str2 = String.format("이름 : %s", str1);
//		String str3 = "이름 : "+ str1;
//		System.out.println(String.format("이름 : %s", str1));
//		System.out.println(str2);
//		System.out.println(str3);
		
//		String name = "Alice";
//		int age = 25;
//		String formattedString = String.format("이름: %s, 나이: %d", name, age);
//		System.out.println(formattedString);
//		
//		String leftAligend = String.format("%-10s: %d", "ID", 123);
//		String rightAligend = String.format("%10s: %d", "ID", 123);
//		System.out.println(leftAligend);
//		System.out.println(rightAligend);
		
//		String str1 = String.format("안녕 내이름은 %s이고 사는곳은 %s", "홍길동", "대전");
//		System.out.println(str1);
		
//		String str1 = String.format("안녕 내이름은 %s이고 사는곳은 %s 다니는"+"학교는 %s 입니다.", "홍길동", "대전", "휴먼");
//		System.out.println(str1);
		
//		String str1 = String.format("나이는 %d", 20);
//		System.out.println(str1);
		
//		String str1 = String.format("나이는 %d, 키는 %f", 20, 170.3);
//		System.out.println(str1);
		
		System.out.println(String.format(":%f:", 3.141592));
		System.out.println(String.format(":%+f:", 3.141592));
		System.out.println(String.format(":%10f:", 3.141592));
		System.out.println(String.format(":%10.3f:", 3.141592));
		System.out.println(String.format(":%-10.3f:", 3.141592));
		System.out.println(String.format(":%%f:", 3.141592));

	}

}

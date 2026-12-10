package com.the.ex;

public class StringFormatEx151_07 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		
		System.out.println("이름 입력 >>");
		String name = sc.nextLine();
		System.out.println("나이 입력 >>");
		int age = Integer.parseInt(sc.nextLine());
		System.out.println("키 입력 >>");
		double stature = Double.parseDouble(sc.nextLine());
		String str1 = String.format("당신의 이름은 %s입니다. 당신의 나이는 %d입니다. 당신의 키는 %.1f입니다.", name, age, stature);
		System.out.println(str1);
		
		sc.close();
	}

}

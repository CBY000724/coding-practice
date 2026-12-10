package com.the.ex;

public class StringFormatEx151_13 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		
		System.out.println("전체 박스 개수 입력 >>");
		int a = Integer.parseInt(sc.nextLine());
		System.out.println("한박스의 연필 개수 입력 >>");
		int b = Integer.parseInt(sc.nextLine());
		System.out.println("연필 가격 입력 >>");
		int c = Integer.parseInt(sc.nextLine());
		int totalCost = a * b * c;
		String str1 = String.format("총 비용은 %d원입니다.", totalCost);
		System.out.println(str1);
		
		sc.close();
	}

}

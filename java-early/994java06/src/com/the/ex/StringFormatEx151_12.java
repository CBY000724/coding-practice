package com.the.ex;

public class StringFormatEx151_12 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		
		System.out.println("구매할 연필 박스 수 입력 >>");
		int a = Integer.parseInt(sc.nextLine());
		System.out.println("추가로 구매할 연필 수 입력 >>");
		int b = Integer.parseInt(sc.nextLine());
		int totalCount = a * 12 + b;
		int totalCost = totalCount * 1000;
		String str1 = String.format("총 가격은 %d원 입니다.", totalCost);
		System.out.println(str1);
		
		sc.close();
		

	}

}

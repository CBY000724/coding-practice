package com.cby.day20260806.controlex;

public class Class290_03 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		
		System.out.print("숫자입력: ");
		int num = Integer.parseInt(sc.nextLine());
		
		if(num % 3 == 0 || num % 7 == 0) {
			System.out.println("3또는 7의 배수");
		}
		if(num % 2 == 0 && num % 5 == 0) {
			System.out.println("2와 5의 배수");
		}
		
		sc.close();

	}

}

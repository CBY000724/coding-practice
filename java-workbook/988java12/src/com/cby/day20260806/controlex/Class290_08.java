package com.cby.day20260806.controlex;

public class Class290_08 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		
		System.out.print("한국 사이즈 입력: ");
		int size = Integer.parseInt(sc.nextLine());
		
		if(size < 90) {
			System.out.println("잘못된 사이즈 입력");
		} else if (size <= 95) {
			System.out.println("S");
		} else if (size <= 100) {
			System.out.println("M");
		} else if (size <= 105) {
			System.out.println("L");	
		} else if (size <= 120) {
			System.out.println("XL");
		} else if (size > 120) {
			System.out.println("XXL");
		}
		
		sc.close();
 
	}

}

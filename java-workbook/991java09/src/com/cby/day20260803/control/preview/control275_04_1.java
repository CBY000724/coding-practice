package com.cby.day20260803.control.preview;

public class control275_04_1 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		
		System.out.print("점수 입력: ");
		int a = Integer.parseInt(sc.nextLine());
		
		if (a >= 90) {
			System.out.println("수");
		}else if(a >= 80) {
			System.out.println("우");
		}else if(a >= 70) {
			System.out.println("미");
		}else if(a >= 60) {
			System.out.println("양");
		}else {
			System.out.println("가");
		}
		
		sc.close();

	}

}

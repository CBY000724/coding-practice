package com.cby.day20260806.controlex;

public class Class290_05 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		
		System.out.println("나이입력: ");
		int age = Integer.parseInt(sc.nextLine());
		System.out.println("버스카드 결제여부(true or false): ");
		Boolean a = Boolean.parseBoolean(sc.nextLine());
		
		if(age <= 15) {
			if(a == true) {
				System.out.println("버스요금은 1200원 입니다.");
			} else {
				System.out.println("버스요금은 1300원 입니다.");
			}
		} else {
			if(a == true) {
				System.out.println("버스요금은 1500원 입니다.");
			} else {
				System.out.println("버스요금은 1600원 입니다.");
				
			}
		}
		
		sc.close();

	}

}

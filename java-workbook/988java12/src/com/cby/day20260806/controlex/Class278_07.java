package com.cby.day20260806.controlex;

public class Class278_07 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		
		System.out.print("나이 입력: ");
		int age = Integer.parseInt(sc.nextLine());
		
		if(age < 8) {
			System.out.println("미취학 아동");
		} else if (age >= 8 && age < 14) {
			System.out.println("초등학생");
		} else if (age >= 14 && age < 17) {
			System.out.println("중학생");
		} else if (age >= 17 && age < 20) {
			System.out.println("고등학생");
		} else {
			System.out.println("성인(대학생 이상)");
		}
		
		sc.close();

	}

}

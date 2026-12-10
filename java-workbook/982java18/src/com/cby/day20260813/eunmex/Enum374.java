package com.cby.day20260813.eunmex;

public class Enum374 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		
		System.out.print("계절을 입력하세요 (SPRING, SUMMER, AUTUMN, WINTER): ");
		String input = sc.nextLine().trim().toUpperCase();
		
		Season currentSeason = Season.valueOf(input);
		
		switch(currentSeason) {
		case SPRING:
			System.out.println("꽃 구경하기");
			break;
		case SUMMER:
			System.out.println("해수욕");
			break;
		case AUTUMN:
			System.out.println("단풍 구경하기");
			break;
		case WINTER:
			System.out.println("눈싸움");
			break;
		}
		sc.close();

	}

}

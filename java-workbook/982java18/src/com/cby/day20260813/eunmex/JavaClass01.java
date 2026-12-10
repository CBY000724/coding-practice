package com.cby.day20260813.eunmex;

public class JavaClass01 {

	public static void main(String[] args) {

		Season courrentSeason = Season.SPRING;

		switch (courrentSeason) {
		case Season.SPRING:
			System.out.println("꽃구경");
			break;
		case SUMMER:// 같은 패키지일땐 Season. 생략가능
			System.out.println("해수욕");
			break;
		case Season.AUTUMN:
			System.out.println("단풍 구경");
			break;
		case Season.WINTER:
			System.out.println("눈싸움");
			break;
		default:
			break;
		}

	}

}

package com.the.ex;

public class StringFormatEx151_02 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		
		System.out.println("첫번째 점의 x 위치 입력 >>");
		int x1 = Integer.parseInt(sc.nextLine());
		System.out.println("첫번째 점의 y 위치 입력 >>");
		int y1 = Integer.parseInt(sc.nextLine());
		
		System.out.println("두번째 점의 x 위치 입력 >>");
		int x2 = Integer.parseInt(sc.nextLine());
		System.out.println("두번째 점의 y 위치 입력 >>");
		int y2 = Integer.parseInt(sc.nextLine());
		
		double dis = Math.sqrt((x2-x1)*(x2-x1) + (y2-y1)*(y2-y1));
		String str1 = String.format("두 점의 거리는 %.3f입니다.", dis);
		System.out.println(str1);
		
		sc.close();
	}

}

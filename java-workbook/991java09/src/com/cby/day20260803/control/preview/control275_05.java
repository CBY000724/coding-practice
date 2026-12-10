package com.cby.day20260803.control.preview;

public class control275_05 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		
		System.out.print("숫자 입력(1 ~ 5): ");
		int a = Integer.parseInt(sc.nextLine());
		
		switch (a) {
		case 1:
			System.out.println("일");
			break;
		case 2:
			System.out.println("이");
			break;
		case 3:
			System.out.println("삼");
			break;
		case 4:
			System.out.println("사");
			break;
		case 5:
			System.out.println("오");
			break;
		default:
			System.out.println("1 ~ 5사이의 숫자가 아닙니다");
			break;
			
		}
		sc.close();

	}

}

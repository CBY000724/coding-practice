package com.cby.day20260804.logic.preview;

public class Logic287_11 {

	public static void main(String[] args) {
//		java.util.Scanner sc = new java.util.Scanner(System.in);
//		
//		System.out.print("사이즈 입력: ");
//		int a = Integer.parseInt(sc.nextLine());
//		System.out.print("목둘레 입력: ");
//		int b = Integer.parseInt(sc.nextLine());
//		System.out.print("가슴둘레 입력: ");
//		int c = Integer.parseInt(sc.nextLine());
//		System.out.print("팔길이 입력: ");
//		int d = Integer.parseInt(sc.nextLine());
//		System.out.print("허리둘레 입력: ");
//		int e = Integer.parseInt(sc.nextLine());
//		
//		if (a < 90) {
//			System.out.println("잘못된 수치 입력");
//		} else if(a <= 95) {
//			System.out.println("S");
//		} else if(a <= 100) {
//			System.out.println("M");
//		} else if(a <= 105) {
//			System.out.println("L");
//		} else if(a <= 120) {
//			System.out.println("XL");
//		} else {
//			System.out.println("XXL");
//		}
//
//		if (b < 33) {
//			System.out.println("잘못된 수치 입력");
//		} else if(b <= 35) {
//			System.out.println("S");
//		} else if(b <= 37) {
//			System.out.println("M");
//		} else if(b <= 39) {
//			System.out.println("L");
//		} else if(b <= 42) {
//			System.out.println("XL");
//		} else if(b <= 45) {
//			System.out.println("XXL");
//		} else {
//			System.out.println("잘못된 수치 입력");
//		}	
//			
//		if (c < 86) {
//			System.out.println("잘못된 수치 입력");
//		} else if(c <= 91) {
//			System.out.println("S");
//		} else if(c <= 102) {
//			System.out.println("M");
//		} else if(c <= 112) {
//			System.out.println("L");
//		} else if(c <= 122) {
//			System.out.println("XL");
//		} else if(c <= 132) {
//			System.out.println("XXL");
//		} else {
//			System.out.println("잘못된 수치 입력");
//		}
//		
//		if (d < 78) {
//			System.out.println("잘못된 수치 입력");
//		} else if(d <= 81) {
//			System.out.println("S");
//		} else if(d <= 84) {
//			System.out.println("M");
//		} else if(d <= 86) {
//			System.out.println("L");
//		} else if(d <= 89) {
//			System.out.println("XL");
//		} else if(d <= 91) {
//			System.out.println("XXL");
//		} else {
//			System.out.println("잘못된 수치 입력");
//		}
//		
//		if (e < 28) {
//			System.out.println("잘못된 수치 입력");
//		} else if(e <= 29) {
//			System.out.println("S");
//		} else if(e <= 31) {
//			System.out.println("M");
//		} else if(e <= 34) {
//			System.out.println("L");
//		} else if(e <= 37) {
//			System.out.println("XL");
//		} else if(e <= 40) {
//			System.out.println("XXL");
//		} else {
//			System.out.println("잘못된 수치 입력");
//		}
		java.util.Scanner sc = new java.util.Scanner(System.in);
		
		System.out.println("신체 사이즈 측정");
		System.out.println("1. 한국 사이즈, 2. 목둘레, 3. 가슴둘레, 4. 팔길이, 5. 허리둘레");
		System.out.print("입력할 항목의 번호를 입력: ");
		int type = Integer.parseInt(sc.nextLine());
		
		System.out.print("수치 입력: ");
		int size = Integer.parseInt(sc.nextLine());
		String result = "";
		
		switch(type) {
		case 1:
			if(size < 90) result = "잘못된 수치 입력";
			else if(size <= 95) result = "S";
			else if(size <= 100) result = "M";
			else if(size <= 105) result = "L";
			else if(size <= 120) result = "XL";
			else result = "XXL";
			break;
		case 2:
			if(size < 33) result = "잘못된 수치 입력";
			else if(size <= 35) result = "S";
			else if(size <= 37) result = "M";
			else if(size <= 39) result = "L";
			else if(size <= 42) result = "XL";
			else if(size <= 45) result = "XXL";
			else result = "잘못된 수치 입력";
			break;
		case 3:
			if(size < 86) result = "잘못된 수치 입력";
			else if(size <= 91) result = "S";
			else if(size <= 102) result = "M";
			else if(size <= 112) result = "L";
			else if(size <= 122) result = "XL";
			else if(size <= 132) result = "XXL";
			else result = "잘못된 수치 입력";
			break;
		case 4:
			if(size < 78) result = "잘못된 수치 입력";
			else if(size <= 81) result = "S";
			else if(size <= 84) result = "M";
			else if(size <= 86) result = "L";
			else if(size <= 89) result = "XL";
			else if(size <= 91) result = "XXL";
			else result = "잘못된 수치 입력";
			break;
		case 5:
			if(size < 28) result = "잘못된 수치 입력";
			else if(size <= 29) result = "S";
			else if(size <= 31) result = "M";
			else if(size <= 34) result = "L";
			else if(size <= 37) result = "XL";
			else if(size <= 40) result = "XXL";
			else result = "잘못된 수치 입력";
			break;
			
			default:
				result = "올바른 번호를 입력하세요";
				break;
		}
		
		System.out.println("해당하는 미국 사이즈: "+ result);
		
		sc.close();
		}

	}


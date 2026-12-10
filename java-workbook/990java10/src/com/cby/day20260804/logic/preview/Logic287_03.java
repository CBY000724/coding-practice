package com.cby.day20260804.logic.preview;

public class Logic287_03 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		
		System.out.print("숫자입력: ");
		int a = Integer.parseInt(sc.nextLine());
		
		
		if (a % 3 == 0 || a % 7 == 0) {
			System.out.println("3또는 7의 배수");
		} if (a % 2 == 0 && a % 5 == 0) {
			System.out.println("2와 5의 배수");	
		}
		
		sc.close();
		}
		
		

	}



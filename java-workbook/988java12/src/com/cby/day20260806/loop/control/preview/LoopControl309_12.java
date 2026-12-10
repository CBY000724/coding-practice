package com.cby.day20260806.loop.control.preview;

public class LoopControl309_12 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);

		System.out.print("첫번째 숫자 입력: ");
		int a = Integer.parseInt(sc.nextLine());
		System.out.print("두번째 숫자 입력: ");
		int b = Integer.parseInt(sc.nextLine());

//		int gcd = 1;
//
//		for (int i = 1; i <= a && i <= b; i++) {
//			if (a % i == 0 && b % i == 0) {
//				gcd = i;
//			}
//		}
//		int lcm = (a * b) / gcd;
//		
//		System.out.println("최소공배수: "+lcm);
		
		int i = 1;
		while(true) {
			if(i % a == 0 && i % b == 0) {
				System.out.println("최소공배수: "+i);
				break;
			}
			i++;
		}
		
		
		
		
		sc.close();
	}

}

package com.cby.day20260805.loop.control.preview;

public class LoopControl309_07_08 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		int max = 0;
		
		System.out.print("첫번째 숫자 입력: ");
		int a = Integer.parseInt(sc.nextLine());
		System.out.print("두번째 숫자 입력: ");
		int b = Integer.parseInt(sc.nextLine());
		
		for(int i = 1;i<=a;i++) {
			if(a % i == 0 && b % i == 0) {
				System.out.print(i+" ");
				max = i;
			}
			
		}
		System.out.println("\n최대공약수: "+max);
		
		sc.close();

	}

}

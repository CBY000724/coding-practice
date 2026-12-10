package com.cby.day20260810.loopcontrolex;

public class LoopControl325_08_09 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		
		System.out.print("첫번째 숫자 입력: ");
		int a = Integer.parseInt(sc.nextLine());
		System.out.print("두번째 숫자 입력: ");
		int b = Integer.parseInt(sc.nextLine());
		int max = 0;
		
		for(int i = 1;i<=b;i++) {
			if(a % i == 0 && b % i == 0){
				System.out.println(i);
				max = i;	
			}
		}
		System.out.println("최대공약수: "+max);
		
		sc.close();

	}

}

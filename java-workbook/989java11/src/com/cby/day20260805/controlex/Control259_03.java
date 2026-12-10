package com.cby.day20260805.controlex;

public class Control259_03 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		
		System.out.print("숫자 입력: ");
		int a = Integer.parseInt(sc.nextLine());
		
		if(126 % a == 0){
			System.out.println("126의 약수입니다");
		} else {
			System.out.println("126의 약수가 아닙니다");
		}

		sc.close();
	}

}

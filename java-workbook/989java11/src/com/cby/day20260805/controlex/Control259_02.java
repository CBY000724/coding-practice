package com.cby.day20260805.controlex;

public class Control259_02 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		
		System.out.print("숫자 입력: ");
		int a = Integer.parseInt(sc.nextLine());
		
		if(a < 0) {
			a  = a * -1;
		}
		System.out.println("절대값: "+a);
		
		sc.close();
		

	}

}

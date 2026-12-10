package com.cby.day20260803.control.preview;

public class control258_10 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		
		System.out.print("숫자를 입력하세요: ");
		int result = Integer.parseInt(sc.nextLine());
		
		if (result == 0) {
			result = 0; //System.out.println(0); 은 입력받아서 출력하는게 아니라 단순 출력이므로 X
		} else {
			result = 1;
		}
		System.out.println(result);
		
		sc.close();

	}

}

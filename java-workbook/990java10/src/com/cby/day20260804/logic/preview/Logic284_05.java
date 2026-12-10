package com.cby.day20260804.logic.preview;

public class Logic284_05 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		
		System.out.print("첫번째 글자 입력: ");
		String str1 = sc.nextLine();
		System.out.print("첫번째 글자 입력: ");
		String str2 = sc.nextLine();
		
		if (str1.equals(str2) == true) {
			System.out.println("str1과 str2는 같습니다.");
		} else {
			System.out.println("str1과 str2는 다릅니다.");
		}
		
		sc.close();

	}

}

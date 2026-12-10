package com.cby.day20260811.loopex;

public class Loop339_08 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		String[] arr = new String[5];

		for (int i = 0; i < arr.length; i++) {
			System.out.println((i + 1) + "번째 문자열 입력: ");
			arr[i] = sc.nextLine();
		}

		System.out.print("찾는 문자열 입력: ");
		String find = sc.nextLine();
		boolean isFind = false;

		for (int i = 0; i < arr.length; i++) {
			if (find.equals(arr[i])) {
				System.out.println(String.format("찾는 문자열은 %d번째 인덱스에 있습니다", i));
				isFind = true;
				break;
			}
		}
		if(!isFind) {
			System.out.println("찾는 문자열은 배열에 없습니다");
		}
		
		sc.close();

	}

}

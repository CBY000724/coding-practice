package com.cby.day20260812.ex.preview;

import java.util.Arrays;

public class Ex408_15 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);

		int[] arr = { 1, 2, 3, 4, 5, 6, 7, 8, 9 };

		System.out.print("이동방향 입력 (왼쪽,오른쪽): ");
		String a = sc.nextLine();
		System.out.print("이동칸수 입력: ");
		int b = Integer.parseInt(sc.nextLine());
		System.out.print("채울숫자 입력: ");
		int c = Integer.parseInt(sc.nextLine());

		if (a.equals("왼쪽")) {
			for (int i = 0; i < arr.length - b; i++) {
				arr[i] = arr[i + b];
			}
			for (int i = arr.length - b; i < arr.length; i++) {
				arr[i] = c;
			}
		} else if(a.equals("오른쪽")) {
			for (int i = arr.length - 1; i >= b; i--) {
				arr[i] = arr[i - b];
			}
			for (int i = 0; i < b; i++) {
				arr[i] = c;
			}
		}
		System.out.println(Arrays.toString(arr));
		sc.close();

	}

}

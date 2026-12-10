package com.cby.day20260812.ex.preview;

import java.util.Arrays;

public class Ex408_16 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);

		int[] arr = { 1, 2, 3, 4, 5, 6, 7, 8, 9 };

		System.out.print("회전방향 입력(1.왼쪽 2.오른쪽): ");
		int spin = Integer.parseInt(sc.nextLine());
		System.out.print("회전횟수 입력: ");
		int count = Integer.parseInt(sc.nextLine());

		if (spin == 1) {
			for (int i = 0; i < count; i++) {
				int temp = arr[0];

				for (int j = 0; j < arr.length - 1; j++) {
					arr[j] = arr[j + 1];
				}

				arr[arr.length - 1] = temp;
			}
		} else if (spin == 2) {
			for (int i = 0; i < count; i++) {
				int temp = arr[arr.length - 1];

				for (int j = arr.length - 1; j > 0; j--) {
					arr[j] = arr[j - 1];
				}

				arr[0] = temp;
			}
		}

		System.out.println(Arrays.toString(arr));

		sc.close();

	}

}

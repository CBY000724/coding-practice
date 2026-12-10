package com.cby.day20260810.loop.preview;

public class Loop333_07 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		int[] a = new int[5];

		for (int i = 0; i < a.length; i++) {
			System.out.print("숫자 입력: ");
			int num = Integer.parseInt(sc.nextLine());
			a[i] = num;
		}

		System.out.print("찾을 숫자 입력: ");
		int find = Integer.parseInt(sc.nextLine());

		boolean found = false;

		for (int i = 0; i < a.length; i++) {
			if (a[i] == find) {
				System.out.println(String.format("%d는 %d번 인덱스에 있습니다", find, i));
				found = true;
				break;
			}
		}
		if (!found) {
			System.out.println("입력한 숫자가 배열에 존재하지 않습니다");
		}

		sc.close();

	}

}

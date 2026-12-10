package com.cby.day20260811.loopex;

public class Loop339_07 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);

		int[] arr = new int[5];

		for (int i = 0; i < arr.length; i++) {
			System.out.println((i+1) + "번째 숫자 입력: ");
			arr[i] = Integer.parseInt(sc.nextLine());
		}
		
		System.out.print("찾을 숫자 입력: ");
		int find = Integer.parseInt(sc.nextLine());
		boolean isFind = false;
		
		for (int i = 0; i < arr.length; i++) {
			if (find == arr[i]) {
				System.out.println(String.format("찾는 숫자는 %d번째 인덱스에 있습니다", i));
				isFind = true;
				break;
			}

		}
		if(!isFind) {
			System.out.println("찾는 숫자는 배열에 없습니다");
		}
		
		sc.close();
	}

}

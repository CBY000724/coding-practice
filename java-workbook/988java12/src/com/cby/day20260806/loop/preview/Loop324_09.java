package com.cby.day20260806.loop.preview;

public class Loop324_09 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		
		System.out.print("배열의 크기 입력: ");
		int size = sc.nextInt();
		
		int[] arr = new int[size];
		
		for(int i = 0;i < arr.length;i++) {
			arr[i] = (i % 3) + 1;
		}
		
		for(int i = 0; i < arr.length;i++) {
			System.out.print(arr[i] + " ");
		}
		sc.close();

	}

}

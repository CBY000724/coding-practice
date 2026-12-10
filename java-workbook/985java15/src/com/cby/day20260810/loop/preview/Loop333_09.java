package com.cby.day20260810.loop.preview;
import java.util.Arrays;

public class Loop333_09 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		
		System.out.print("배열의 크기 입력: ");
		int size = Integer.parseInt(sc.nextLine());
		int[] arr = new int[size];
		
		for(int i = 0;i<arr.length;i++) {
			arr[i] = (i % 3) + 1;
		}
		System.out.println(Arrays.toString(arr));

	}

}

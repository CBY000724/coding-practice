package com.cby.day20260811.loopex;

public class ClassStart37 {

	public static void main(String[] args) {
		int arr[] = new int[5];
		
		for(int i=0;i<arr.length;i++) {
			arr[i] = (i+1)*3;
		}
		
		
//		for(int i=0;i<arr.length;i++) {
//			System.out.println(arr[i]);
//		}
		
		for(int i:arr) {
			System.out.println(i);
			
		}

	}

}

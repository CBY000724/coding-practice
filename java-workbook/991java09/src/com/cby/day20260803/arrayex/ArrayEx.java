package com.cby.day20260803.arrayex;
import java.util.Arrays;

public class ArrayEx {

	public static void main(String[] args) {
		int[] numbers = {9, 1, 2, 3, 4, 5};
		
		System.out.println(numbers); //주소
//		numbers = {9, 1, 2, 3, 4, 5}; 중간에 못씀
		System.out.println(Arrays.toString(numbers));
		
		System.out.println(numbers[0]);
		System.out.println(numbers[2]);
		
		numbers[3] = 30;
		System.out.println(Arrays.toString(numbers));
		System.out.println(numbers[0] + numbers[5]);
		
		numbers = new int[10];
		System.out.println(Arrays.toString(numbers));
		//numbers = {1, 2, 3, 4} 중간에 초기화 작업은 불가능하다
		
		int[] arrayWithSize = new int[5];
		System.out.println(Arrays.toString(arrayWithSize));
		
		System.out.println(arrayWithSize.length);
		
//		int a[]={1,2,3};
//		int a[]=new int[3]; 2줄의 코드가
//		a[0]=1; a[1]=2; a[2]=3; 위 코드와 같은 의미이다
	}

}

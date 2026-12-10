package com.cby.day20260814.classex;
class Array{
	public static int sumArr(int[] arr) {
		int sum = 0;
		
		for(int i = 0;i<arr.length;i++) {
			sum = sum + arr[i];
		}
		return sum;
		
	}
}


public class Class29_03 {

	public static void main(String[] args) {
		int[] numbers = {1, 2, 3, 4, 5};
		int sum = Array.sumArr(numbers);
		
		System.out.println(sum);

	}

}

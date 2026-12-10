package com.cby.day20260804.arrayex;
class Human{
	public String name;
	public int age;
}

public class ArrayEx220_01 {

	public static void main(String[] args) {
		int[] arr1 = new int[3];
		arr1[0] = 0;
		arr1[1] = 1;
		arr1[2] = 2;
		System.out.println(arr1[1]);
		
		double[] arr2 = new double[3];
		arr2[0] = 0.0;
		arr2[1] = 1.1;
		arr2[2] = 2.2;
		System.out.println(arr2[1]+arr2[2]);
		
		boolean[] arr3 = new boolean[3];
		arr3[0] = true;
		arr3[1] = false;
		arr3[2] = false;
		System.out.println(arr3[0]);
		
		String[] arr4 = new String[3];
		arr4[0] = "강아지";
		arr4[1] = "고양이";
		arr4[2] = "붕어";
		arr4[0] = arr4[1];
	
		Human arr5[] = new Human[3];
		arr5[0] = new Human();
		arr5[0].name = "홍길동";
		arr5[0].age = 20;
		System.out.println(arr5[0].name);
		
		arr5[1] = new Human();
		arr5[1].name = "홍길동1";
		arr5[1].age = 21;
		System.out.println(arr5[1].name);
		
		arr5[2] = new Human();
		arr5[2].name = "홍길동2";
		arr5[2].age = 22;
		System.out.println(arr5[2].name);
		
		
	}

}

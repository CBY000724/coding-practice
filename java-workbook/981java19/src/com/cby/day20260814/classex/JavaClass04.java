package com.cby.day20260814.classex;

class Function3 {
	// void: 리턴값이 없다. return;을 생략할 수 있다.
	// return을 만나면 뒤에오는 자료형을 메소드 종료후 넘겨준다.
	// return을 만나면 메소드가 종료된다.
	// int, double, String
	public static String f1(String name) {
		String str = name + "님 만나서 반가워요";
		return str;
		// System.out.println("Hello");
	}
	//boolean[]
	public static boolean[] f3(int length) {
		boolean[] arr = new boolean[length];
		for(int i = 0;i<arr.length;i++) {
			if(i % 2 == 0) {
				arr[i] = true;
			} else {
				arr[i] = false;
			}
		}
		return arr;
	}
}

public class JavaClass04 {

	public static void main(String[] args) {
		String s1 = Function3.f1("홍길동:");
		System.out.println(s1);
		
// 		double a =Function3.f1(3,4);
//		System.out.println(a);
//		System.out.println(Function3.f1(9,10));
		
		boolean[] arr = Function3.f3(10);
		for(int i =0;i<arr.length;i++) {
			System.out.println(arr[i]);
		}
			
		
		
		
	}

}

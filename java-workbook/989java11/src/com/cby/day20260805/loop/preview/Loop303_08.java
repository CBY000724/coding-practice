package com.cby.day20260805.loop.preview;

public class Loop303_08 {

	public static void main(String[] args) {
		System.out.println("시작");
		int a = 2;
		int b = 1;
		b++;
		System.out.println(a);
		System.out.println(b);
		
//		for(b = 2;b<15;a=a+1,b=b+a) {
//		} 
//		System.out.println(a);
//		System.out.println(b);
		
		while(b<15) {
			a = a + 1;
			b = b + a;
		}
		System.out.println(a);
		System.out.println(b);
		
		System.out.println("종료");
		


	}

}


package com.cby.day20260812.ex.preview;

public class Ex408_07 {

	public static void main(String[] args) {
		int sum = 0;
		
		for(int i = 1;i<=100;i++) {
			if(i % 2 == 0) {
				sum = sum - i;
			} else {
				sum = sum + i;
			}
		}
		
		System.out.println(sum);

	}

}

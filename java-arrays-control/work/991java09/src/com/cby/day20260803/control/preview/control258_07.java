package com.cby.day20260803.control.preview;

public class control258_07 {

	public static void main(String[] args) {
		boolean b1 = 5!= 3;
		boolean b2 = 5 == 3;
		
		if (b1)
			if (b2)
				System.out.println("1번");
			else
				System.out.println("2번");
		else
			System.out.println("3번");
			System.out.println("4번");

	}
// 2번, 4번이 출력됨. 
// System.out.println("4번"); 이 문장은 else의 중괄호에 묶여있지 않으므로 항상 출력됨.
}

package com.cby.day20260804.logic.preview;

public class Logic284_01 {

	public static void main(String[] args) {
		boolean isFlag1 = true, isFlag2 = true;
		if (isFlag1) {
			if (isFlag2) {
				System.out.println("맞음");
			}else {
				System.out.println("틀림");
			}
		} else {
			if (isFlag2) {
				System.out.println("틀림");
			} else {
				System.out.println("틀림");
			}
			
		}
		if (isFlag1 == true && isFlag2 == true) {
			System.out.println("맞음");

		} else {
			System.out.println("틀림");

		}

	}
}

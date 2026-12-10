package com.cby.day20260810.loopcontrol.preview;

public class LoopControl318_06 {

	public static void main(String[] args) {
		for (int i = 1; i<=10;i++) {
			if (i % 3 == 0) {
				continue;
			}
			System.out.println(i);
		}

	}

}

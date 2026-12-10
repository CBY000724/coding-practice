package com.cby.day20260810.loopcontrol.preview;

public class LoopControl318_07 {

	public static void main(String[] args) {
		int i = 0;
		while (true) {
			i++;
			if (i % 3 == 0) {
				continue;
			}
			if (i >= 5) {
				System.out.println(i);
				break;
			}
		}

	}

}

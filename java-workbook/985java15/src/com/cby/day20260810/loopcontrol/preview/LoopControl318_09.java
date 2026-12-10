package com.cby.day20260810.loopcontrol.preview;

public class LoopControl318_09 {

	public static void main(String[] args) {
		int i = 0;
		while(true) {
			i++;
			if(i % 2 == 0) {
				continue;
			}
			if(i >= 8) {
				System.out.println(i);
				break;
			}
		}

	}

}

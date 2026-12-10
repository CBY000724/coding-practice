package com.cby.day20260810.loopcontrol.preview;

public class LoopControl318_05 {

	public static void main(String[] args) {
		int i = 0;
		while(i < 10) {
			i++;
			if(i % 2 == 1) {
				continue;
			}
			System.out.println(i);
		}

	}

}

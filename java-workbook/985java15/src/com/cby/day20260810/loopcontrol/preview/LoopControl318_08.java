package com.cby.day20260810.loopcontrol.preview;

public class LoopControl318_08 {

	public static void main(String[] args) {
		for(int i = 0; i < 10;i++) {
			if(i%2==1) {
				continue;
			}
			System.out.println(i);
			if(i >= 6) {
				break;
			}
		}

	}

}

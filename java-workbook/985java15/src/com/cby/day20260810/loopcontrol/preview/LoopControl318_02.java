package com.cby.day20260810.loopcontrol.preview;

public class LoopControl318_02 {

	public static void main(String[] args) {
		int a= 5;
		for(int i = 0;i<10;i++) {
			if(i == a) {
				continue;
			}
			System.out.println(i);
		}
		
	}

}

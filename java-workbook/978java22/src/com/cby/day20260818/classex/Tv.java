package com.cby.day20260818.classex;

public class Tv {
	boolean power = false;
	int ch = 0;
	int volume = 0;

	public void button() {
		this.power = !this.power;
		if(this.power) {
			System.out.println("TV가 켜졌습니다");
		} else {
			System.out.println("TV가 꺼졌습니다");
		}
		
	}

	public void chnnel(int ch) {
		if(!power) {
			System.out.println("TV가 꺼져있습니다.");
			return;
		}
		this.ch = ch;
		System.out.println("채널 선택: "+ch);
	}
	public void vol(int volume) {
		if(!power) {
			System.out.println("TV가 꺼져있습니다.");
		return;
		}
		this.volume = volume;
		System.out.println("볼륨: "+volume);
	}
	public void print() {
		if(power) {
			System.out.println(String.format("전원: ON, 채널: %d, 볼륨: %d",
					ch,volume));
		} else {
			System.out.println("TV가 꺼져있습니다");
		}
	}

	public static void main(String[] args) {
		Tv tv = new Tv();
		tv.button();
		tv.chnnel(6);
		tv.vol(10);
		tv.print();
		
	}

}



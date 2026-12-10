package com.cby.day20260818.classex;

public class Score {
	public int korean = 0;
	public int english = 0;
	public int math = 0;
	
	public void total(int korean, int english, int math) {
		this.korean = korean;
		this.english = english;
		this.math = math;
		int sum = korean + english + math;
		double avg = (korean + english + math) / 3.0;
		
		System.out.println("총점: "+sum+" 평균: "+avg);
	}
	
	public static void main(String[] args) {
		Score st1 = new Score();
		st1.total(60, 70, 75);

	}

}

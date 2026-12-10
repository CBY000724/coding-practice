package com.the.ex;

public class ScoreBoard {

	public static void main(String[] args) {
		int[] team1 = { 0, 0, 0, 0, 1, 3, 2, 3, 1 };
		int[] team2 = { 0, 2, 2, 0, 4, 1, 0, 0, 0 };

		int team1TotalScore;
		int team2TotalScore;

		team1TotalScore = team1[0] + team1[1] + team1[2] + 
				team1[3] + team1[4] + team1[5] + team1[6] + team1[7]
				+ team1[8];
		team2TotalScore = team2[0] + team2[1] + team2[2] + 
				team2[3] + team2[4] + team2[5] + team2[6] + team2[7]
				+ team2[8];

		System.out.println("\t1 2 3 4 5 6 7 8 9 R");
		System.out.println(String.format("탬파베이  %d %d %d %d %d %d %d %d %d %d", 
				team1[0], team1[1], team1[2], team1[3],
				team1[4], team1[5], team1[6], team1[7], team1[8], team1TotalScore));
		System.out.println(String.format("토론토    %d %d %d %d %d %d %d %d %d %d", 
				team2[0], team2[1], team2[2], team2[3],
				team2[4], team2[5], team2[6], team2[7], team2[8], team2TotalScore));
	}

}

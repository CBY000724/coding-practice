package com.cby.day20260806.loop.preview;
import java.util.Arrays;

public class Loop321 {

	public static void main(String[] args) {
		int team1[] = {0, 0, 0, 0, 1, 3, 2, 3, 1};
		int team2[] = {0, 2, 2, 0, 4, 1, 0, 0, 0};
		int team1TotalScore = 0;
		int team2TotalScore = 0;
		for(int i = 0;i<team1.length;i++) {
			team1TotalScore = team1TotalScore + team1[i];
			team2TotalScore = team2TotalScore + team2[i];
		}
		System.out.println(team1TotalScore);
		System.out.println(team2TotalScore);
		
		System.out.println(Arrays.toString(team1)+team1TotalScore);
		System.out.println(Arrays.toString(team2)+team2TotalScore);
		

	}

}

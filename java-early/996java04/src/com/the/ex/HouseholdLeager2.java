package com.the.ex;

public class HouseholdLeager2 {
	public static final String EXPENSE_DATE = "2025년 8월 28일";
	public static final String EXPENSE1_CATEGORY = "전자 용품 (건전지 AA)";
	public static final String EXPENSE2_CATEGORY = "사무 기기 (무선 마우스)";
	public static final String EXPENSE3_CATEGORY = "연결 장치 (USE 케이블)";
	public static final int EXPENSE1_UNIT_PRICE = 1500;
	public static final int EXPENSE1_COUNT = 4;
	public static final int EXPENSE2_UNIT_PRICE = 12000;
	public static final int EXPENSE2_COUNT = 1;
	public static final int EXPENSE3_UNIT_PRICE = 3000;
	public static final int EXPENSE3_COUNT = 3;
	public static final boolean EXPENSE1_IS_ESSENTIAL = true;
	public static final boolean EXPENSE2_IS_ESSENTIAL = false;
	public static final boolean EXPENSE3_IS_ESSENTIAL = true;
	public static final int TOTAL_COST = EXPENSE1_UNIT_PRICE * EXPENSE1_COUNT + EXPENSE2_UNIT_PRICE * EXPENSE2_COUNT + EXPENSE3_UNIT_PRICE * EXPENSE3_COUNT;
	public static final double DAILY_BUDGET = 35000.0;
	public static final double REMAINING_BUDGET = DAILY_BUDGET - TOTAL_COST;
	public static final double PERCENT_USED = TOTAL_COST / DAILY_BUDGET * 100.0;
	public static final int ESSENTIAL_COST = EXPENSE1_UNIT_PRICE * EXPENSE1_COUNT + EXPENSE3_UNIT_PRICE * EXPENSE3_COUNT;
	public static final int ESSENTIAL_COUNT = 2;
	public static final int AVERAGE_ESSENTIAL_COST = ESSENTIAL_COST / ESSENTIAL_COUNT;
	
	public static void main(String[] args) {
		System.out.println("===============================");
		System.out.println("  "+EXPENSE_DATE+" 가계부 지출 내역");
		System.out.println("  (숫자, 논리값 상수 중심)");
		System.out.println("===============================");
		System.out.println("1. ["+EXPENSE1_CATEGORY+"]");
		System.out.println("  "+"금액: "+EXPENSE1_UNIT_PRICE * EXPENSE1_COUNT+"원");
		System.out.println("  "+"필수 지출 여부: "+EXPENSE1_IS_ESSENTIAL);
		System.out.println("-------------------------------");
		System.out.println("2. ["+EXPENSE2_CATEGORY+"]");
		System.out.println("  "+"금액: "+EXPENSE2_UNIT_PRICE * EXPENSE2_COUNT+"원");
		System.out.println("  "+"필수 지출 여부: "+EXPENSE2_IS_ESSENTIAL);
		System.out.println("-------------------------------");
		System.out.println("3. ["+EXPENSE3_CATEGORY+"]");
		System.out.println("  "+"금액: "+EXPENSE3_UNIT_PRICE * EXPENSE3_COUNT+"원");
		System.out.println("  "+"필수 지출 여부: "+EXPENSE3_IS_ESSENTIAL);
		System.out.println("-------------------------------");
		System.out.println("[총 지출 합계]");
		System.out.println("총액: "+TOTAL_COST+"원");
		System.out.println("-------------------------------");
		System.out.println("[예산 분석]");
		System.out.println("일일 예산: "+DAILY_BUDGET+"원");
		System.out.println("남은 잔액: "+REMAINING_BUDGET+"원");
		System.out.println("예산 사용 비율: "+PERCENT_USED+"%");
		System.out.println("-------------------------------");
		System.out.println("[필수 지출 분석]");
		System.out.println("필수 지출 총액: "+ESSENTIAL_COST+"원");
		System.out.println("필수 지출 평균: "+AVERAGE_ESSENTIAL_COST+"원");
		System.out.println("===============================");
	}

}

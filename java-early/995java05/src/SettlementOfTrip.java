
public class SettlementOfTrip {

	public static void main(String[] args) {
		String tripDate = "2025년 9월 14일";
		String expenseName1 = "숙소비";
		String expenseName2 = "주유비";
		String expenseName3 = "간식비";
		double dailyLimit = 80000.0;
		double expensePrice1 = 35500.50;
		double expensePrice2 = 25000.0;
		double expensePrice3 = 12300;
		double totalTripCost = expensePrice1 + expensePrice2 + expensePrice3;
		double budgetDifference = dailyLimit - totalTripCost;
		boolean inOverBudget = (dailyLimit <= totalTripCost);
		
		System.out.println("=================================");
		System.out.println(" ["+tripDate+"]"+" 주말 여행 경비 정산");
		System.out.println("=================================");
		System.out.println("- "+expenseName1+":"+" "+expensePrice1+"원");
		System.out.println("- "+expenseName2+":"+" "+expensePrice2+"원");
		System.out.println("- "+expenseName3+":"+" "+expensePrice3+"원");
		System.out.println("---------------------------------");
		System.out.println("총 지출 금액: "+totalTripCost+"원");
		System.out.println("예산 한도: "+dailyLimit+"원");
		System.out.println("남은(초과) 금액: "+budgetDifference+"원");
		System.out.println("예산 초과 여부: "+inOverBudget);
		System.out.println("=================================");
	}

}

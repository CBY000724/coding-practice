
public class AllowanceManagement {

	public static void main(String[] args) {
		//초기 용돈
		int monthlyAllowance = 100000;
		int dayCount = 1;
		
		System.out.println("===================================");
		System.out.println("\t[9월 용돈 사용 기록]");
		System.out.println("===================================");
		System.out.println("초기 용돈 ("+dayCount+"일차 잔액):"+" "+monthlyAllowance+"원");
		
		//지출 1 (서적 구매)
		int bookCost = 15000;
		monthlyAllowance = monthlyAllowance - bookCost;
		dayCount = 2;
		
		System.out.println("--- 지출 발생 ---");
		System.out.println(dayCount+"일차 지출: "+"서적 구매"+" "+"(-"+bookCost+"원)");
		System.out.println("현재 잔액: "+monthlyAllowance+"원");
		
		int dinnerCost = 22500;
		monthlyAllowance = monthlyAllowance - dinnerCost;
		dayCount = 3;
		
		//지출 2 (저녁 식사)
		System.out.println("--- 지출 발생 ---");
		System.out.println(dayCount+"일차 지출: "+"저녁 식사"+" "+"(-"+dinnerCost+"원)");
		System.out.println("현재 잔액: "+monthlyAllowance+"원");
		System.out.println("===================================");
	}
}

public class JavaPrac {

	public static void main(String[] args) {
//		java.util.Scanner scanner = new java.util.Scanner(System.in);
//		System.out.println("문자열을 입력해주세요.");
//		String str1 = scanner.nextLine();
//		System.out.println("본인이 입력한 문자열은"+str1+"입니다.");
		
		java.util.Scanner sc = new java.util.Scanner(System.in);
		System.out.println("정수입력>>");
		int i = Integer.parseInt(sc.nextLine());
		System.out.println(i);
		
		java.util.Scanner dou = new java.util.Scanner(System.in);
		System.out.println("실수입력>>");
		double d = Double.parseDouble(dou.nextLine());
		System.out.println(d);
		
		java.util.Scanner bool = new java.util.Scanner(System.in);
		System.out.println("불리언입력>>");
		boolean b = Boolean.parseBoolean(bool.nextLine());
		System.out.println(b);
		
		java.util.Scanner str = new java.util.Scanner(System.in);
		System.out.println("문자열입력>>");
		String str4 = str.nextLine();
		System.out.println(str4);
		
	}

}
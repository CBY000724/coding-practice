package com.cby.day20260819.bankex;

import java.util.ArrayList;
import java.util.Scanner;

import com.cby.day20260819.ArrayListex.LoginUserState;
import com.cby.day20260819.ex.BankUser;

public class ExecuteBank {

	// 프로그램 실행중 현재 상태 저장
	public static LoginUserState loginUserState = LoginUserState.LOGOUT;

	// 로그인한 사용자 저장
	public static BankUser loginUser = null;

	// 관리자 정보 등록
	public static BankUser adminUser = new BankUser("admin", "1234", 0);

	// 전체 사용자
	public static ArrayList<BankUser> bankUserList = new ArrayList<BankUser>();

	// 사용자 입력
	public static Scanner sc = new Scanner(System.in);
	public static String inputId = null;
	public static String inputPw = null;
	public static double inputAccount = 0;

	public static void main(String[] args) {
		bankUserList.add(new BankUser("user1", "user1", 0));
		bankUserList.add(new BankUser("user2", "user2", 0));
		bankUserList.add(new BankUser("user3", "user3", 0));

		while (!loginUserState.equals(LoginUserState.EXIT)) {
			// 로그인 작업
			// 로그인 상태 초기화
			loginUserState = LoginUserState.LOGOUT;
			// 로그인 관련 사용자 입력
			System.out.println("ID 입력 종료를 원하면 exit 입력 >> ");
			ExecuteBank.inputId = sc.nextLine();
			if(!ExecuteBank.inputId.equals("exit")) {
				System.out.println("PW 입력>> ");
				ExecuteBank.inputPw = sc.nextLine();
			}
			
			// exit 종료 처리
			if (ExecuteBank.inputId.equals("exit")) {
				loginUserState = LoginUserState.EXIT;
				break;
			}
			// 유저 로그인
//			boolean isFind = false;
			for (BankUser bankUser : bankUserList) {
//				if(bankUser.getId().equals(ExecuteBank.inputId && 
//						bankUser.getPw().equals(ExecuteBank.inputPw)){
				if (bankUser.equals(new BankUser(ExecuteBank.inputId, ExecuteBank.inputPw, 0))) {
					System.out.println("로그인 성공");
					ExecuteBank.loginUser = bankUser;
					System.out.println(ExecuteBank.loginUser);
					ExecuteBank.loginUserState = LoginUserState.USER_LOGIN;
//					isFind = true;
					break;
				}
			}
			if (ExecuteBank.loginUserState != LoginUserState.USER_LOGIN) {
				// if(!isFind) {
				System.out.println(("없는 유저 입니다. 관리자를 확인해 보겠습니다."));
			}
			// 어드민 로그인
			// 유저 로그인 실패했을 경우에만 실행되는 if문
			if (!loginUserState.equals(LoginUserState.USER_LOGIN)) {
				if (ExecuteBank.adminUser.equals(new BankUser(inputId, inputPw, 0))) {
					System.out.println("관리자로그인 성공");
					loginUserState = LoginUserState.ADMIN_LOGIN;
				} else {
					System.out.println("관리자 로그인 실패 다시 입력해 주세요>> ");
				}
			}
			switch (loginUserState) {
			case ADMIN_LOGIN:
				// 어드민 관련 메뉴
				boolean isAdmMenu = true;
				while (isAdmMenu) {
					System.out.println("관리자 메뉴 작업");
					System.out.println("1.계정추가 2.계정삭제 3.id,pw 변경 4.모든 사용자 출력 5.종료 >>");
					switch (sc.nextLine()) {
					case "1":
						System.out.println("추가할 id 입력 >>");
						ExecuteBank.inputId = sc.nextLine();
						System.out.println("추가할 pw 입력 >>");
						ExecuteBank.inputPw = sc.nextLine();
						ExecuteBank.bankUserList.add(new BankUser(inputId, inputPw, 0));
						break;
					case "2":
						System.out.println("삭제할 id 입력 >>");
						ExecuteBank.inputId = sc.nextLine();
						System.out.println("삭제할 pw 입력 >>");
						ExecuteBank.inputPw = sc.nextLine();
						ExecuteBank.bankUserList.remove(new BankUser(inputId, inputPw, 0));
						break;
					case "3":
						BankUser preBankUser;
						BankUser nextBankUser;

						System.out.println("변경전 id 입력>>");
						ExecuteBank.inputId = sc.nextLine();
						System.out.println("변경전 pw 입력>>");
						ExecuteBank.inputPw = sc.nextLine();
						preBankUser = new BankUser(inputId, inputPw, 0);

						System.out.println("변경후 id 입력>>");
						ExecuteBank.inputId = sc.nextLine();
						System.out.println("변경후 pw 입력>>");
						ExecuteBank.inputPw = sc.nextLine();
						nextBankUser = new BankUser(inputId, inputPw, preBankUser.getAccount());

						if (ExecuteBank.bankUserList.contains(preBankUser)) {
							int preUserIndex = ExecuteBank.bankUserList.indexOf(preBankUser);
							ExecuteBank.bankUserList.set(preUserIndex, nextBankUser);
						} else {
							System.out.println("변경전 유저 정보를 잘못 입력했습니다.");
						}
						break;
					case "4":
						System.out.println("모든 사용자 출력");
						for (BankUser item : ExecuteBank.bankUserList) {
							System.out.println(item);
						}
						break;
					case "5":
						isAdmMenu = false;
						System.out.println("관리자 메뉴를 종료합니다.");
						break;
					default:
						isAdmMenu = false;
						System.out.println("알수 없는 선택으로 메뉴를 종료합니다.");
						break;
					}
				}
				break;
			case USER_LOGIN:
				// 사용자 관련 메뉴
				boolean isUseMenu = true;
				while(isUseMenu) {
					System.out.println("사용자 메뉴 작업");
					System.out.println("1.입금 2.출금 3.잔액조회 4.종료 >>");
					switch(sc.nextLine()) {
					case "1":
						System.out.println("입금액 입력>>");
						ExecuteBank.inputAccount = Double.parseDouble(sc.nextLine());
						ExecuteBank.loginUser.setAccount(
								ExecuteBank.loginUser.getAccount()+ExecuteBank.inputAccount);
						System.out.println(ExecuteBank.loginUser);
						break;
					case "2":
						System.out.println("출금액 입력>>");
						ExecuteBank.inputAccount = Double.parseDouble(sc.nextLine());
						ExecuteBank.loginUser.setAccount(
								ExecuteBank.loginUser.getAccount()-ExecuteBank.inputAccount);
						System.out.println(ExecuteBank.loginUser);
						break;
					case "3":
						System.out.println("사용자 잔액정보");
						System.out.println(ExecuteBank.loginUser);
						break;
					case "4":
						System.out.println("사용자 메뉴를 종료");
						isUseMenu = false;
						break;
					default:	
					}
				}
				break;
			case LOGOUT:
				System.out.println("로그인 작업 실패 다시 시도해 주세요");
				loginUserState = LoginUserState.LOGOUT;
				break;
			case EXIT:
				System.out.println("프로그램 종료");
				loginUserState = LoginUserState.EXIT;
				break;
			default:
				System.out.println("알수 없는 프로그램 상태");
				loginUserState = LoginUserState.EXIT;
				break;
			}

		}
		System.out.println("프로그램 종료");

		sc.close();
	}

}

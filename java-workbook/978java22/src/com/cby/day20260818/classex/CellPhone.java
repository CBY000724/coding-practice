package com.cby.day20260818.classex;

public class CellPhone {
	public String name = "";
	public String number = "";
	public String message = "안녕";
	public String sendName = "";
	public String sendNumber = "";
	public CellPhone(String name,String number) {
		this.name = name;
		this.number = number;
	}
	public void sendInput(String sendName, String sendNumber, String message) {
		this.sendName = sendName;
		this.sendNumber = sendNumber;
		this.message = message;
	}
	public void sendInput(String sendName, String sendNumber) {
		this.sendName = sendName;
		this.sendNumber = sendNumber;
	}
	public void sendMsgButton() {
		System.out.println(String.format("%s(%s)님이 %s(%s)님에게 %s(이)라는 메시지를 보냈습니다",
				name,number,sendName,sendNumber,message));
	}
	public void sendButton() {
		System.out.println(String.format("%s(%s)님이 %s(%s)님에게 전화를 겁니다.",
				name,number,sendName,sendNumber));
	}
	
	public static void main(String[] args) {
		CellPhone phone = new CellPhone("홍길동","010-1111-1111");
		phone.sendInput("홍길남","010-2222-2222","안녕");
		phone.sendMsgButton();
		phone.sendInput("홍길남","010-2222-2222");
		phone.sendButton();

	}

}

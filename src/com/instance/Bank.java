package com.instance;

class BankAccount{
	String name;
	static String bankname="SBI";
	void show() {
		System.out.println("Name:"+name+"\nBank:"+bankname);
	}
}

public class Bank {

	public static void main(String[] args) {
		BankAccount b = new BankAccount();
		b.name="Ravi";
		b.show();

	}

}

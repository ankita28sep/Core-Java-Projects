package com.tka.may15;

public class ATM {
	
	public static void main(String[] args) {
		System.out.println(Bank.balance);	
	Bank u1=new Bank();
	System.out.println(Bank.balance);
	u1.withdraw(200);
	System.out.println(Bank.balance);
	Bank u2=new Bank();
	u2.withdraw(200);
	System.out.println(Bank.balance);

	}

}

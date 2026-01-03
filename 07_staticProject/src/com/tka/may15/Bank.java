package com.tka.may15;

public class Bank {
	public static int  balance=1000;
	public void withdraw(int amt) {
		if(balance>amt) {
		balance-=amt;
		}else {
			System.out.println("Insufficient balane");
		}
	}
}

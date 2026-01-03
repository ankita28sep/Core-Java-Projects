package com.tka.june6;

public class SBIBank implements Runnable {
	private static int balance=1000;
	@Override
	public void run() {
		payNow(200);
	}
	public synchronized static void payNow(int amt) {
		System.out.println("we need to pay "+amt+" to "+Thread.currentThread().getName());
		if(amt>balance) {
			System.out.println("insufficient balance "+balance);
		}else {
			balance-=amt;
			System.out.println("paid "+ amt+", remaining balance is  " +balance);
		}
		
	}
}
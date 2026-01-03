package com.tka.june16;

public class SBI extends Gpay {
	private static int balance=1000;
	@Override 
	public void payNow(int amt) throws MyExecption {
		if(amt<=0 || amt>balance)  {
		throw new MyExecption("amount can not be negative");	
		}else {
			balance-=amt;
			System.out.println(amt+ " amount paid , remaining balance is "+balance);
		}
	}
}

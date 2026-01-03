package com.tka.may5;

public class TotalDigits {
	public int numberOfDigits(int n) {
		int num=0;
		
		while(n>0){
			n=n/10;
			num++;
		}
		
		return num;
	}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		TotalDigits t1=new TotalDigits();
		int number=5869302;
		System.out.println("given number have "+t1.numberOfDigits(number) +" digits ");
	}

}

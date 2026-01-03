package com.tka.may5;

public class Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ReverseNumber n=new ReverseNumber ();
		int number=123;
		System.out.println("total number of digits in this number: "+n.numberOfDigits(number));
		n.reverseNumber(number);
		int reversed=0;
		while(number>0) {
			int num=number%10;
			reversed=reversed*10+num;
			number/=10;
			
		}
		System.out.println(reversed);
	}

}

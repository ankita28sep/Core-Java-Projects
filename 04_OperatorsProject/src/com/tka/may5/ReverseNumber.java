package com.tka.may5;

public class ReverseNumber extends TotalDigits {
	public void reverseNumber(int num) {
		int reversed=0;
		if(num==0) {
			System.out.println("given number is 0");
		}else {
			while(num!=0) {
				int digit=num%10;
				reversed=reversed*10+digit;
				num/=10;
			}
			System.out.println("reversed number is : "+reversed);
		}
	}
	
	

}

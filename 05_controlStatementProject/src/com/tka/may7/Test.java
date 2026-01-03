package com.tka.may7;

public class Test {

	public static void main(String[] args) {
		//Age checking
		int jay=20;
		int viru=24;
		int basanti=20;
		CheckAge a=new CheckAge();
		a.checkOldYoung(jay, viru);
		a.checkOlder(jay, viru, basanti);
		a.checkYoungest(jay, viru, basanti);
		//check last digits
		int n=239656;
		CheckLastDigit d=new CheckLastDigit();
		
		int lastDigit=d.checkLastDigit(n);
		int secondLastDigit=d.checkLastTwoDigits(n);
		if(lastDigit==7) {
			System.out.println("last digit is 7");
		}else {
			System.out.println("last digit is not 7");
		}
	
		System.out.println("Last digit of "+n+" is "+lastDigit);
		if((n/10)%10==2) {
			System.out.println(" second last digit is 2");
		}else {
			System.out.println(" second last digit is not 2");
		}
		System.out.println("last two digit of "+n+" are "+secondLastDigit);	
	}

}

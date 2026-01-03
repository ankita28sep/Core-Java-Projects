package com.tka.may7;

public class CheckLastDigit {

	int checkLastDigit(int n) {
		int lastDigit;
		lastDigit=n%10;
		return lastDigit;
	}
	int checkLastTwoDigits(int n) {		
		int secondLast=n%100;	
		return secondLast;
	}
}

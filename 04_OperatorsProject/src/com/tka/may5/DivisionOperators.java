package com.tka.may5;

public class DivisionOperators {
	public static int unitPlaceDigit(int n) {
		System.out.println("given number is: "+ n);
		int lastDigit=n%10;
		return lastDigit;
	}
	 
		public static int tensPlaceDigit(int n) {
			System.out.println("given number is: "+ n);
			int SecondlastDigit=n%100;
			return SecondlastDigit;
		}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int number=126456;
		System.out.println("last unit place digit in this number is: "+ DivisionOperators.unitPlaceDigit(number));
		int n2=9875630;
		System.out.println("last unit place digit in this number is: "+ DivisionOperators.unitPlaceDigit(n2));
		System.out.println(" second last  place digit in this number is: "+ DivisionOperators.tensPlaceDigit(number));
	}

}

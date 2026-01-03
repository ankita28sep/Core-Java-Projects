package com.tka.may7;

public class CheckPositveNegative {

	public static void main(String[] args) {
		
// Half condition check
		int n = 24;
		if (n > 0) {
			System.out.println("Number is Positive");
		}
// Using if - else:
		int no = -47;
		if (no > 0) {
			System.out.println("Number is Positive");
		} else {
			System.out.println("Number is negative");
		}
// Using if-else if-else
		int number=0;
		if (number > 0) {
			System.out.println("Number is Positive");
		} else if (number== 0) {
			System.out.println("Number is zero");
		} else {
			System.out.println("Number is negative");

		}
	

}
}

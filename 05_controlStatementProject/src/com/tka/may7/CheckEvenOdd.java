package com.tka.may7;

public class CheckEvenOdd {

	public static void main(String[] args) {
//1st approach
		int n = -4;
		if (n % 2 == 0) {
			System.out.println("Number is even");
		} else {
			System.out.println("Number is odd");
		}
//2nd approach
//cannot be applicable for negative numbers
		int no = -89;
		if (no % 2 == 1) {
			System.out.println("Number is odd");
		} else {
			System.out.println("Number is even");
		}
//3rd approach
		int num = -30;
		if (num % 2 != 0) {
			System.out.println("Number is odd");
		} else {
			System.out.println("Number is even");
		}
//Shubham's Approach
		//checking the LSB bit 
		int number = 903;
		if ((number & 1) == 1) {
			System.out.println("Number is odd");
		} else {
			System.out.println("Number is even");
		}
	}

}

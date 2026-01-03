package com.tka.may8;

import java.util.Scanner;

public class DivisibleByNum {

		void checkDivisibleBy(int n) {
			System.out.println("Number Divisible by"+n);
		for(int i=89;i<111;i++) {
			if(i%n==0) {
				System.out.println(i);
			}
		}	
		}
		void checkDivisibleBy(int n1,int n2) {
			System.out.println("Numbers from 1 to 50\nDivisible by "+ n1+"  are FIZZ"+"\nDivisible by "+ n2+"  are BUZZ"+"\nDivisible by both are FizzBUZZ  ");
		for(int i=1;i<50;i++) {
			if(i%n1==0 && i%n2==0) {
				System.out.println("FizzBUZZ");
			}else if(i%n1==0) {
				System.out.println("FIZZ");
			}else if(i%n2==0) {
				System.out.println("BUZZ");
			}else {
				System.out.println(i);
			}
		}	
		}	
}

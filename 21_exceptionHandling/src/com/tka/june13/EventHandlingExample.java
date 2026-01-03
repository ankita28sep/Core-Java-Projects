package com.tka.june13;

import java.util.InputMismatchException;
import java.util.Scanner;

public class EventHandlingExample {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number: ");
		try {
		int a=sc.nextInt();
		}catch(InputMismatchException i) {
			System.out.println("Invalid Input");
		}
		int []arr= {1,56,84,96,35,9};
		int m []= {45,76,7,65,85};
		System.out.println(4/4);
		System.out.println(4/2);
		System.out.println(4/3);
		try {
		System.out.println(4/0);
		}catch(ArithmeticException e) {
			System.out.println("Infinite");
		}finally {
			System.out.println(" Finally Always runs ");
		}
		
		
		System.out.println(4/4);
		try {
			System.out.println(arr[1]+m[3]);
		}catch(ArrayIndexOutOfBoundsException e) {
			System.out.println("Array index out of bounds");
		}
		System.out.println(arr[1]+m[4]);
	}

}

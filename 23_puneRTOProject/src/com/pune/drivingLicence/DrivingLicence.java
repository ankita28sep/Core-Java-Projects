package com.pune.drivingLicence;

import java.util.Scanner;

public class DrivingLicence {

	public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	String name;
	System.out.print("Enter your name: ");
	name=sc.nextLine();
	int age;
	System.out.print("Enter youe age: ");
	age=sc.nextInt();
	if(age<18) {
		System.out.println(name+", your age is too low for driving licence.");
		AgeTooLowException e=new AgeTooLowException("Age less than 18 years");
		throw e;
	}else if(age>65) {
		System.out.println(name+", your age is too high for driving licence.");
		AgeTooHighException e=new AgeTooHighException("Age high than 65 years");
		throw e;
	}else {
		System.out.println(name+", You are elidgible for driving licence.");
	}
	}

}

package com.tka.switchCase;

import java.util.InputMismatchException;
import java.util.Scanner;

public class MenuCalculator {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		int choise=0;
		double n1,n2,result;	
		System.out.println("Enter your choise");
		do {
			System.out.println("\n1.Addition");
			System.out.println("2.Substraction");
			System.out.println("3.Multiplication");
			System.out.println("4.Division");
			System.out.println("5.Reminder");
			System.out.println("6.Square");
			System.out.println("7.Exit");
			try {
				choise=sc.nextInt();
				}catch(InputMismatchException e){
					System.out.println("Invalid Input");
				}
			//switch statements
			switch(choise) {
			case 1://Addition
				System.out.print("Enter first number: ");
				n1=sc.nextDouble();
				System.out.print("Enter Second Number: " );
				n2=sc.nextDouble();
				result=n1+n2;
				System.out.println("\nAddition is: "+result);
				break;
			case 2://Subtraction
				System.out.print("Enter first number: ");
				n1=sc.nextDouble();
				System.out.print("Enter Second Number: " );
				n2=sc.nextDouble();
				result=n1-n2;
				System.out.println("\nSubtraction is: "+result);
				break;
			case 3://multiplication
				System.out.print("Enter first number: ");
				n1=sc.nextDouble();
				System.out.print("Enter Second Number: " );
				n2=sc.nextDouble();
				result=n1*n2;
				System.out.println("\nMultiplication is: "+result);
				break;
			case 4://division
				System.out.print("Enter first number: ");
				n1=sc.nextDouble();
				System.out.print("Enter Second Number: " );
				n2=sc.nextDouble();
				result=n1/n2;
				System.out.println("\nDivision is: "+result);
				break;
			case 5://reminder
				System.out.print("Enter first number: ");
				n1=sc.nextDouble();
				System.out.print("Enter Second Number: " );
				n2=sc.nextDouble();
				result=n1%n2;
				System.out.println("\nreminder is: "+result);
				break;
			case 6://square
				System.out.print("Enter first number: ");
				n1=sc.nextDouble();
				result=n1*n1;
				System.out.println("square of "+n1+"  is "+result);
				break;
			case 7:
				System.out.println("Exiting calculator.....");
				break;
			}
			
		}while(choise!=7);
		sc.close();
	}

}

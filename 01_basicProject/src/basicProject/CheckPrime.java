package basicProject;

import java.util.InputMismatchException;
import java.util.Scanner;

public class CheckPrime {

	public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter a Number: ");
	int n = 0;
	try {
	 n=sc.nextInt();
	}catch(InputMismatchException e) {
		System.out.println("Invalid Input");
	}
	boolean isPrime=false;
	if(n<=1) {
		isPrime=false;
	}else {
		for(int i=3;i<n;i++) {
			if(n%i==0) {
				isPrime=false;
				break;
			}else {
				isPrime=true;
			}
		}
		
	}
	if(isPrime) {
		System.out.println(n+" is a Prime number");
	}else {
		System.out.println(n+" is not a Prime number");
	}
	
	

	}

}

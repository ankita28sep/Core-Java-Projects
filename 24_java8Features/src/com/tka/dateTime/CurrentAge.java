package com.tka.dateTime;

import java.time.LocalDate;
import java.time.Period;
import java.util.Scanner;

public class CurrentAge {

	public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter 1st birth date in dd/mm/yy format: ");
	System.out.print("day: ");
	int dd=sc.nextInt();
	System.out.print("month: ");
	int mm=sc.nextInt();
	System.out.print("year: ");
	int yy=sc.nextInt();
	LocalDate birthdate=LocalDate.of(yy, mm, dd) ;
	LocalDate today=LocalDate.now();
	Period age=Period.between(birthdate, today);
	System.out.println("You are existing since "+age.getYears()+" years ,"+age.getMonths()+" months and "+age.getDays()+" days .");
	
	
	
	System.out.println("Enter 2nd birth date in dd/mm/yy format: ");
	System.out.print("day: ");
	int day=sc.nextInt();
	System.out.print("month: ");
	int month=sc.nextInt();
	System.out.print("year: ");
	int year=sc.nextInt();
	
	
	LocalDate birthdate2=LocalDate.of(year, month, day) ;
	
	Period difference=Period.between(birthdate, birthdate2);
	System.out.println("your age is differencing by "+difference.getYears()+" years ,"+difference.getMonths()+" months and "+difference.getDays()+" days .");
	}

}

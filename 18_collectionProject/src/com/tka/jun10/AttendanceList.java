package com.tka.jun10;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

public class AttendanceList {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Integer>stud=new ArrayList<>();
		for(int i=1;i<=10;i++) {
			stud.add(i);
		}
		System.out.println(" total students in class: "+stud);
		List<Integer>javaAttendance=Arrays.asList(1,5,3,7,9,3,2,5,5,5,9);
	
		System.out.println(" Attendance list: "+javaAttendance);
		Set<Integer>presentStuds=new TreeSet<>(javaAttendance);	
		System.out.println(" Total students present :"+presentStuds.size());
		System.out.println(" Uniq roll no in attendance sheet :"+presentStuds);
		List<Integer>absent=new ArrayList<>();
		for(int s:stud) {
				if(!presentStuds.contains(s)) {
					absent.add(s);
				}
		}
		System.out.println("absent students are: "+absent);
	}
}


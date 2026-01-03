package com.tka.june4;

public class studentNameProcessor {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String students[]= {"vaishnavi","ankita","anjali","samarth","sumit","vishal","vidya","rohit","vinay"};
		for(int i=0;i<students.length;i++) {
		System.out.print(students[i]+" ");
		}
		System.out.println("\nstudents names starts with v:");
		for(int i=0;i<students.length;i++) {
			String name=students[i];
			if(name.toLowerCase().startsWith("v")) {
				System.out.println(name);
			}
			}
			System.out.println("students names ends with t:");
			for(int i=0;i<students.length;i++) {
				String name=students[i];
				if(name.toLowerCase().endsWith("t")) {
					System.out.println(name);
				}		}
			for(int i=0;i<students.length;i++) {
				String name=students[i];
				String  capitaNames=name.toUpperCase();
				System.out.print(capitaNames+" ");
			}
	}

}

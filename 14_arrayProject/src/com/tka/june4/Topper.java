package com.tka.june4;

public class Topper {
	public static int topperMarks(int[]marks){
		int toppermarks=marks[0];
		int secondTopper=marks[1];
		int minMarks=marks[2];
		for(int i=0;i<marks.length;i++) {
			if(marks[i]>toppermarks) {
				secondTopper=toppermarks;
				toppermarks=marks[i];
				}else if(marks[i]>secondTopper&& marks[i]!=toppermarks) {
										secondTopper=marks[i];
								}
			}
		    minMarks=marks[0];		   
			System.out.println("first Topper marks are="+ toppermarks);
			System.out.println( "second Topper marks are="+secondTopper);
			System.out.println("minimum marks are "+minMarks);
			return 0;
}
	}
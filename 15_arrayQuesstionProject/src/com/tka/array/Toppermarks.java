package com.tka.array;

public class Toppermarks {

	public static int TopperMarks(int[]marks) {
		int topper=marks[0];
		for(int i=0;i<marks.length;i++) {
			if (marks[i]>topper) {
				topper=marks[i];
			}
		}
		return topper;
	}
}

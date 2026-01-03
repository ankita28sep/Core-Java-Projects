package com.tka.array;

import java.util.Arrays;

public class TestMarks {
	public static void lowestMarks(int []marks) {
	
		Arrays.sort(marks);
		int lowestmarks=marks[0];
		System.out.println(lowestmarks);
	}
}

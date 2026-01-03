package com.tka.jun18;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class MapingMethod {

	public static void main(String[] args) {
		List<Integer> marks = Arrays.asList(99, 86, 98, 70, 91, 66, 89);
		List<Integer> newMarks = marks.stream().map(m -> {
			if (m > 95) {
				return m;
			} else {
				return m + 5;
			}

		}).collect(Collectors.toList());
		System.out.println("old marks : " + marks);
		System.out.println("new marks : " + newMarks);

	}

}

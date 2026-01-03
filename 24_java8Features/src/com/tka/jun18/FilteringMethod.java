package com.tka.jun18;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class FilteringMethod {

	public static void main(String[] args) {
	List<Integer>marks=Arrays.asList(98,89,56,78,90,66,92,76);
	List<Integer>toppers=marks.stream().filter(m->m>85).collect(Collectors.toList());
	System.out.println("mark list= "+marks);
	System.out.println("topper mark list= "+toppers);
	List<Integer>evenmarks=marks.stream().filter(m->m%2==0).collect(Collectors.toList());
	System.out.println("even marks="+evenmarks);
	
	}

}

package com.tka.jun10;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

public class ListArraySets {

	public static void main(String[] args) {
	List<Integer>marksdb= Arrays.asList(87,76,35,98,35,80,95,98,87,89,94);
	System.out.println("marksdb="+marksdb);
	Set<Integer>sortedmarks=new TreeSet<>(marksdb);
	System.out.println("sorted array using treeset= "+sortedmarks);
	List<Integer>getmarks= new ArrayList<>(sortedmarks);
	System.out.println("topper marks="+getmarks.get(getmarks.size()-1));
	System.out.println("Lower marks ="+getmarks.get(0));
	int count=0;
	for(Integer i:marksdb) {
		if(i==getmarks.get(getmarks.size()-1)) {
		
			count++;
		}
		
	}
	System.out.println("number of topper students:"+count);
	}

}

package com.tka.jun10;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;
public class Sets {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("HashSet");
		Set<Integer>hs=new HashSet<>();
		hs.add(10);
		hs.add(-20);
		hs.add(40);
		hs.add(10);
		hs.add(30);
		hs.add(10);
		hs.add(30);
		System.out.println(hs);
		for(Integer i: hs) {
			if(i<30) {
				continue;
			}
			System.out.println(i);
		}
		System.out.println("TreeSet");
		Set<Integer>ts=new TreeSet<>();
		ts.add(10);
		ts.add(-20);
		ts.add(40);
		ts.add(10);
		ts.add(30);
		ts.add(10);
		ts.add(30);
		System.out.println(ts);
		for(Integer i: ts) {
			if(i<0) {
				break;
			}
			System.out.println(i);
		}
		System.out.println("LinkedHashSet");
		Set<Integer>lhs=new LinkedHashSet<>();
		lhs.add(10);
		lhs.add(-20);
		lhs.add(40);
		lhs.add(10);
		lhs.add(30);
		lhs.add(10);
		lhs.add(30);
		System.out.println(lhs);
		for(Integer i: lhs) {
			if(i<0) {
				System.out.println("Negative number");
			}
			System.out.println(i);
		}
	}

}

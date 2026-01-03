package com.tka.jun9;

import java.util.LinkedList;
import java.util.List;

public class Example {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	//	Vector<Integer> al=new Vector<>();
	//	Vector<Integer> al=new Vector<>();
	//	LinkedList<Integer> al=new LinkedList<>();
		List<Integer> al=new LinkedList<>();
		al.add(50000);
		al.add(450000);
		al.add(3000000);
		//displaying list
		System.out.println("Salary list :"+al);
		List<String>list=new LinkedList<>();
		list.add("ankita");
		list.add("anushka");
		list.add("vaishnavi");
		list.add("vidya");
		list.add("anjali");
		list.add("kashyap");
		for(int i=0;i<list.size();i++) {
			System.out.println(list.get(i));
		}
		///Enhanced for loop
		for(String s:list) {
			System.out.println(s);
		}
		
	}

}

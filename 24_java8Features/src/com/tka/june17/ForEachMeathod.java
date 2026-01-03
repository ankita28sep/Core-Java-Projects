package com.tka.june17;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

public class ForEachMeathod {

	public static void main(String[] args) {
		List<String>fruits=new ArrayList<>();
		fruits.add("Bluberry");
		fruits.add("orange");
		fruits.add("Mango");
		fruits.add("Apple");
		fruits.add("Banana");
		fruits.forEach(fruit->System.out.println(fruit));
		Set<Integer>roll=new TreeSet<>();
		roll.add(1);
		roll.add(2);
		roll.add(3);
		roll.add(4);
		roll.add(5);
		roll.add(6);
		roll.add(7);
		roll.add(8);
		roll.forEach(r->System.out.println(r));
		fruits.forEach(System.out::println);
		Map<Integer,String>student=new HashMap<>();
		student.put(1, "aari");
		student.put(2, "merry");
		student.put(3, "harry");
		student.put(4, "bora");
		student.put(5, "jax");
		student.put(6, "alton");
		student.forEach((key,value)->System.out.println("roll no= "+key+" name= "+value));
	}

}

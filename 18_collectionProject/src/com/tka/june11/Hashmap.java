package com.tka.june11;

import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

public class Hashmap {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Map<Integer,String>hm=new HashMap<>();
		hm.put(01, "mrunal ");
		hm.put(03, "harsh ");
		hm.put(04, "atharv");
		hm.put(05, "amar ");
		hm.put(06, "aadi");
		System.out.println(hm);
		Map<Integer,Integer>tm=new TreeMap<>();
		tm.put(01,54);
		tm.put(02, 87);
		tm.put(03,20);
		tm.put(04, 45);
		tm.put(05,76);
		tm.put(06, 100);
		System.out.println(tm);
		System.out.println(tm.get(1));//returns the value on passing the key
		System.out.println(tm.keySet());//returns the keyset
		for(Integer roll:tm.keySet()){
			System.out.println(roll+"="+tm.get(roll));
		}
}
}
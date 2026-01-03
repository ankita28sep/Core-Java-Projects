package com.tka.june11;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Movies {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Map<String,List<String>>movies=new HashMap<>();
		List<String>casting1=Arrays.asList("Dipika","SRK");
		movies.put("Chennai Express", casting1);
		List<String>casting2=Arrays.asList("prem","preeti");
		movies.put("Ham sath sath hai", casting2);
		List<String>casting3=Arrays.asList("poonam","name");
		movies.put("Vivah", casting3);
		List<String>casting5=Arrays.asList("SRK","Kajol","Rani mukerji");
		movies.put("Kuch Kuch hota hai", casting5);
		List<String>casting4=Arrays.asList(" shradhha","Aditya roy");
		movies.put("Ashiqi2", casting4);
		System.out.println(movies);
		int count=0;
		for(String s:movies.keySet()) {
			
			for(String cast:movies.get(s)) {
				
				if(cast=="SRK") {
					count++;
				System.out.println(cast);
				}		
				}
		
			System.out.println(s+"="+movies.get(s));
		}System.out.println("no.of times SRK worked:"+count);
		
	}

}

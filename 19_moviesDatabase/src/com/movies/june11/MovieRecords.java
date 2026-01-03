package com.movies.june11;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MovieRecords {

	public static void main(String[] args) {
		
		
			AllMovies a=new AllMovies();
			Map<Integer,Map<String,String>>m=new HashMap<>();
		
			m.put(2000,a.movies00);
			m.put(2001, a.movies01);
			m.put(2002, a.movies02);
			m.put(2003, a.movies03);
			m.put(2004, a.movies04);
			
			for(Integer year:m.keySet()) {
				Map<String,String>m00=m.get(year);
				System.out.println();
				System.out.println("YEAR = "+year+" MOVIES ");	
				System.out.println();
				for(String name:m00.keySet()) {
					String cast=m00.get(name);
					System.out.println("name   = "+name);
					System.out.println("casting = "+cast);
				}
			
			}
			
			
			
		}	

	
	}



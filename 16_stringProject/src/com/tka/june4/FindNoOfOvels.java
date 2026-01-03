package com.tka.june4;

public class FindNoOfOvels {
	public static int noOfOvels(String str) {
		int count = 0;
		String[] words = str.split(" ");

		char[] ovels = { 'a', 'e', 'i', 'o', 'u', 'A', 'E', 'I', 'O', 'U' };
		for (int i = 0; i < words.length; i++) {
			System.out.println(words[i]);
			for (int j = 0; j < words[i].length(); j++) {
				for (int k = 0; k < ovels.length - 1; k++) {
					if (ovels[k] == words[i].charAt(j)) {
						System.out.println("vowels : "+ovels[k]);
						count++;
					}
				}
			}
		}
		System.out.println(str.toLowerCase());
		System.out.println(str.toUpperCase());
	
		return count;
	}

}

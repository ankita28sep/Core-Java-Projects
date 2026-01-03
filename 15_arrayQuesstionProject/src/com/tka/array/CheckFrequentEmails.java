package com.tka.array;

public class CheckFrequentEmails {
	public static void checkEmails(String emails[],String email) {
		int count=0;
		int delete=0;
		for(int i=0;i<emails.length;i++) {
			if(emails[i]==email) {
				count++;
			}
		}
		for(int j=count;j>1;j--) {
			delete++;
		}
		System.out.println(count);
		 System.out.println("you need to delete "+email+ " "+delete +" times.");	
	}
}

package com.tka.array;

public class Test {

	public static void main(String[] args) {
		int marks[]= {89,78,94,88,66,77,98};
		int topper=Toppermarks.TopperMarks(marks);
		System.out.println(topper);
		String emails[]= {"spirtual@gmail.com","ankita@gmail.com","spirtual@gmail.com","john@gmail.com","aisha@gmail.com","ankita@gmail.com","spirtual@gmail.com" ,  "sam@gmail.com","spirtual@gmail.com"};
		CheckFrequentEmails.checkEmails(emails, "spirtual@gmail.com");
		TestMarks.lowestMarks(marks);
	
	int[]ascsortedarray=SortingArray.ascorder(marks);
	for(int i=0;i<ascsortedarray.length;i++) {
	System.out.println(i +" : "+ascsortedarray[i]);
	}
		
		int[]sortedarray=SortingArray.descorder(marks);;
		for(int i=0;i<sortedarray.length;i++) {
		System.out.println(i +" : "+sortedarray[i]);
		}
	}

}

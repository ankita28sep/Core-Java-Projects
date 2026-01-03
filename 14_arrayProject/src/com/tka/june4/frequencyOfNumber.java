package com.tka.june4;

public class frequencyOfNumber {
	public int findFrequentElement(int[]arr,int n) {
		int count=0;
		for(int i=0;i<arr.length;i++) {
			if(arr[i]==n) {
				count++;
			}			
		}
		System.out.println("the number "+n+" is repeated "+count+" times.");
		System.out.println("you need to delete "+(count-1)+" times to make it unique.");
		return 0;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[]marks= {70,80,57,80,98,78,54,80,79,88,80,50,70,88,98,54};
		frequencyOfNumber  f=new frequencyOfNumber () ;
		f.findFrequentElement(marks,80);
		f.findFrequentElement(marks, 70);
		f.findFrequentElement(marks, 50);
		f.findFrequentElement(marks, 88);
		f.findFrequentElement(marks, 54);
	}

}

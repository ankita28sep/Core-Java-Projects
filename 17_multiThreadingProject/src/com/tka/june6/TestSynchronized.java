package com.tka.june6;

public class TestSynchronized {

	public static void main(String[] args) {
		
		for(int i=0;i<3;i++) {
			
		SBIBank u1=new SBIBank();
		Thread t1=new Thread(u1);
		t1.setName("AMAZON");
		t1.start();
		SBIBank u2=new SBIBank();
		Thread t2=new Thread(u2);
		t2.setName("MYNTRA");
		t2.start();}

	}

}

package com.tka.june16;

public class Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a=72;
		int b=7;
		if(b==7) {
			MyExecption e=new MyExecption("divide by 7");
			throw e;
		}else {
			System.out.println("division is "+a/b);
		}
	}

}

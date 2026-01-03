package com.tka.june17;

public class Test {

	public static void main(String[] args) {
// Accessing abstract method By using anonymous class
		I1 i1 = new I1() {
			@Override
			public int compute(int a, int b) {
				return a + b;
			}
	};
		int sum=i1.compute(78,40);
		System.out.println("sum is "+sum);
		
		int addition = i1.compute(30, 40);
		System.out.println("addition is  "+addition);

		//same way
		I1 i3 = new I1() {
			@Override
			public int compute(int a, int b) {
				return a - b;
			}
		};
		int sub = i3.compute(50, 25);
		System.out.println(sub);
		
	//same same but different
		I1 i5 = (int a, int b) -> a - b;
		int substraction = i3.compute(89, 45);
		System.out.println(substraction);
		
	//lambda bhai 
		I1 i2 = (n, m) -> n + m;
		int s2 = i2.compute(70, 04);
		System.out.println(s2);
		
		//again nd again
		I1 a = new I1() {
			@Override
			public int compute(int n, int m) {
				return m / n;
			}
		};
		int division = a.compute(substraction, sum);
		System.out.println(division);
		
		//lambda bhai
		I1 m = (int x, int y) -> x % y;
		int rem = m.compute(10, 2);
		System.out.println("reminder is: " + rem);
		
		I1 b=(v,y)->v-y;
		int h=b.compute(2, 1);
		System.out.println(h);
	}
}

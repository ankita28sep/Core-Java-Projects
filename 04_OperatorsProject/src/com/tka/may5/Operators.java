package com.tka.may5;

public class Operators {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("ARITHMATIC OPERATORS");
		int a=10;
		int b=5;
		System.out.println("Two numbers are "+a+" and " +b);
		int sum=a+b;
		int sub=a-b; 
		int mul=a*b;
		int div=a/b;
		int rem=a%b;
		System.out.println("adiition is: "+sum);
		System.out.println("substraction is: "+sub);
		System.out.println("multipliction is: "+mul);
		System.out.println("division is: "+div);
		System.out.println("reminder is: "+rem);
		int p=11;
		int v=2;
		float m=p/v;
		System.out.println(m);
		int n=123;
		System.out.println(n);
		n=n/10;
		System.out.println(n);
		n=n/10;
		System.out.println(n);
		n=n/10;
		System.out.println(n);
		System.out.println("RELATIONAL/COMPARISION OPERATORS");
		int x=40;
		int y=30;
		System.out.println(x>y);
		System.out.println(x<y);
		System.out.println(x==y);
		System.out.println(x!=y);
		System.out.println(x>=y);
		System.out.println(x<=y);
		System.out.println("Logical operators");
		boolean t=true;
		boolean f=false;
		System.out.println("Logical AND operator");
		System.out.println(t && f);
		System.out.println(f && t);
		System.out.println(f && f);
		System.out.println(t && t);
		System.out.println("Logical OR operator");
		System.out.println(t || f);
		System.out.println(f || t);
		System.out.println(f || f);
		System.out.println(t ||t);
		System.out.println("Logical NOT operator");
		System.out.println(t !=f);
		System.out.println(f !=t);
		System.out.println("Assignment operators");
		int age=10;
		System.out.println("age is: "+age);
		age+=5;
		System.out.println("age is: "+age);
		age-=2;
		System.out.println("age is: "+age);
		age*=10;
		System.out.println("age is: "+age);
		age/=2;
		System.out.println("age is: "+age);
		age%=5;
		System.out.println("age is: "+age++);
		age++;
		System.out.println("age is: "+age);
		++age;
		System.out.println("age is: "+age);
		age--;
		System.out.println("age is: "+age);
		--age;
		System.out.println("age is: "+age);
		System.out.println("Bitwise operators");
		System.out.println(2&3);
		System.out.println(2|3);
		System.out.println(2!=3);
		System.out.println(2^3);
		int g=5;
		int h=8;
		System.out.println(g&h);
	
		
	}

}

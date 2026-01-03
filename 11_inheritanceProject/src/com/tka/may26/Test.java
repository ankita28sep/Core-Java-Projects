package com.tka.may26;

public class Test {

	public static void main(String[] args) {
		System.out.println("single inheritance");
	Parent p=new Parent();
	p.property();
	System.out.println(p.money);
	Parent p1=new Child();
	p1.property();
	Child c=new Child();
	c.property();
	c.property();
	System.out.println("multilevel inheritance");
	System.out.println("GP dynamic dispatch ");
	Gp g1=new P();
	System.out.println(g1.amt);
	g1.m1();
	System.out.println("P dynamic dispatch ");
	P p2=new C();
	p2.m2();
	p2.m1();
	
	
	System.out.println("Grand parent property.");
	Gp gp=new Gp();
	gp.m1();
	System.out.println(" parent's property.");
	P pa=new P();
	pa.m1();
	pa.m2();
	
	System.out.println(" Child's property.");
	C z=new C();
	z.m1();
	z.m2();
	z.m3();
	P jay=new Child2();
	jay.m1();
	Gp viru=new Child2();
	viru.m1();
	Child2 c2=new Child2();
	c2.m1();
	c2.m2();
	}

}

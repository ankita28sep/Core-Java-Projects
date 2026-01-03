package multipleInheritance;

public class Test {

	public static void main(String[] args) {
		System.out.println("child class object");
		A a=new A();
		a.m1();
		a.m2();
		a.m3();
		a.m4();
		System.out.println("I3-A class object");
	I3 a1=new A();
	a1.m1();
	a1.m2();
	a1.m3();
	I1.m2();
	System.out.println("I1-A class object");
	I1 a2=new A();
	a2.m1();
	a2.m3();
	System.out.println("I2-A class object");
	I2 a3=new A();
	a3.m2();	
	}

}

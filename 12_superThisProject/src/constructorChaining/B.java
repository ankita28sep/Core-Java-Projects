package constructorChaining;

public class B extends A{
	
	public B() {
	
		System.out.println("B's constructor");
	}
	int n=20;
	void display() {
		int n=30;
		System.out.println(n);
		System.out.println(this.n);
		System.out.println(super.n);
		
	}
}

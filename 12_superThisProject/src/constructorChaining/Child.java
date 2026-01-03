package constructorChaining;

public class Child extends Parent {
	
	Child(){
		System.out.println("child class constructor called");
	}
	@Override
	public void marry() {
		super.marry();
		System.out.println("Girl b");
	}
	
}

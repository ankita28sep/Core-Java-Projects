package tka.hybridinheritance;

public class Cat extends Animal{
	Cat(){
		System.out.println("Cat class constructor");
	}
	@Override
	public void sound() {
		System.out.println("Cat mewos");
	}
	void eat() {
		System.out.println("cats eat meat");
	}
}

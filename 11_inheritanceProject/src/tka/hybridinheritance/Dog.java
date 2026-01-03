package tka.hybridinheritance;

public class Dog extends Animal{
	Dog(){
		System.out.println("DOG'S constructor");
	}
	@Override
	public void sound() {
		System.out.println("dog's bho bho bho bho bho bhobho");
	}
	void eat() {
		System.out.println("dogs eat meat");
	}
}

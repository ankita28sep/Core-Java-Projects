package tka.hybridinheritance;

public class TestAnimals {

	public static void main(String[] args) {
		System.out.println("Animal's reffernce variable");
		Animal a=new Animal();
		a.sound();
		a.legs();
		System.out.println("Animal's reffernce variable,dog's object");
		Animal d=new Dog();
		d.sound();
		d.legs();
		System.out.println("Animal's reffernce variable,Cat's object");
		Animal c=new Cat();
		c.sound();
		c.legs();
		System.out.println("Dog's reffernce variable");
		Dog dog=new Dog();
		dog.sound();
		dog.legs();
		dog.eat();
		System.out.println("Cat's reffernce variable");
		Cat cat=new Cat();
		cat.sound();
		cat.legs();
		cat.eat();
		System.out.println("Cat's reffernce variable,PetCat's object");
		Cat c1=new PetCat();
		c1.sound();
		c1.legs();
		c1.eat();
		System.out.println("PetCat's reffernce variable");
		PetCat p1=new PetCat();
		p1.sound();
		p1.legs();
		p1.eat();
		p1.color();
		
	}

}

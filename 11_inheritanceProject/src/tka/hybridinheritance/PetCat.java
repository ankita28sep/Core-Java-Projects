package tka.hybridinheritance;

public class PetCat extends Cat{
	PetCat(){
		System.out.println("my pet");
	}
	
void color() {
	System.out.println("creamy white");
	}
	
	@Override
	void eat() {
		System.out.println("cats eat softmeat");
	}
	
}


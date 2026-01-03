package constructorChaining;

public class Test extends Object {

	public static void main(String[] args) {
	Student s1=new Student(01,"John",99);
	System.out.println(s1);
	System.out.println(s1.getRoll());
	System.out.println(s1.getName());
	System.out.println(s1.getMarks());
	B obj=new B();
	System.out.println(obj.n);
	obj.display();
	
	}

}

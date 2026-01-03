package multipleInheritance;

public interface I1 {
	public void m1();
	public static void m2() {
		System.out.println(" I1 static method");
	}
	public default void m3() {
		System.out.println(" default method");
	}
	
}

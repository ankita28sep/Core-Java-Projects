package constructorChaining;

public class Student {
	private int roll;
	private String name;
	private int marks;
	Student(int roll){
		this.roll=roll;
	}
	Student(int roll,String name){
	 this(roll);
	 this.name=name;
	}
	Student(int roll,String name,int marks){
		this(roll,name);
			this.marks=marks;
		}
	public int getRoll() {
		return roll;
	}
	public void setRoll(int roll) {
		this.roll = roll;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getMarks() {
		return marks;
	}
	public void setMarks(int marks) {
		this.marks = marks;
	}
	
	}


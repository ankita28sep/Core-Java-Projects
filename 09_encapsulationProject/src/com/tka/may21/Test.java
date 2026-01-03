package com.tka.may21;

public class Test {

	public static void main(String[] args) {
	Student s1=new Student(01,"ankita",89);
	s1.getMarks(13456);
	s1.changeMarks(90);
	System.out.println(s1.getMarks(347668));
	//PLayer class
	Player p1=new Player(45,"Rohit Sharma",6000,0,"MI");
	System.out.println("Jersey no: "+p1.getJn()+" name: "+p1.getName()+" runs: "+p1.getRuns()+" wickets: "+p1.getWicket()+" team: "+p1.getTeam());
	p1.setJn(93);
	p1.setName("Bumrah");
	p1.setRuns(0);
	p1.setWickets(756);
	System.out.println("Jersey no: "+p1.getJn()+" name: "+p1.getName()+" runs: "+p1.getRuns()+" wickets: "+p1.getWicket()+" team: "+p1.getTeam());
	Player p2=new Player();
	p2.setJn(8);
	p2.setTeam("CSK");
	p2.setName("jaddu bhai");
	System.out.println(p2);
	
	}

}

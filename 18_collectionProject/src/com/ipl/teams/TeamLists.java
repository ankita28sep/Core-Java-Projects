package com.ipl.teams;

import java.util.LinkedList;
import java.util.List;

public class TeamLists {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//dynamic dispatch-->list-->LinkedList ,TeamMI :className, MI2020: listName, TeamMI: object;
		System.out.println("IPL SEASON 13TH");
		System.out.println("Top 4 Qualifiers");
		System.out.println(" MI");
		System.out.println(" DC");
		System.out.println(" SRH");
		System.out.println(" RCB");
		List<TeamMI> MI2020 =new LinkedList<>();
	   MI2020.add(new TeamMI("Rohit Sharma",45,332,0));
		MI2020.add(new TeamMI("Quinton de kock",81,503,0));
		MI2020.add(new TeamMI("Ishan Kishan",33,516,0));
		MI2020.add(new TeamMI("Suryakumar Yadav",63,480,0));
		MI2020.add(new TeamMI("Hardik Pandya",33,281,0));
		MI2020.add(new TeamMI("Jasprit Bumrah",93,0,27));
		MI2020.add(new TeamMI("Trent Boult",45,0,25));
		MI2020.add(new TeamMI("Rahul Chahar",45,0,15));
		MI2020.add(new TeamMI("James Pattinson",45,0,11));
		MI2020.add(new TeamMI("Krunal  Pandya",45,0,6));
		MI2020.add(new TeamMI("Jayant Yadav",45,0,3));
		System.out.println("team 1");
		System.out.println("IPL CHAMPIONS");
		System.out.println("Team: "+TeamMI.team+"   Titles: "+TeamMI.titles);
		
	for(TeamMI i: MI2020) {
		
		if(i.getName()=="Rohit Sharma") {
			System.out.println("The Caption of MI");
		}
		if(i.getName()=="Jasprit Bumrah") {
			System.out.println("The Top Wicket-Taker for MI");
		}
		
		System.out.println("  player Name: "+i.getName()+", Jercey no: "+ i.getJn()+", Runs: "+i.getRuns()+", Wickets: "+i.getWickets());
		}
	List<TeamDC>DC2020=new LinkedList<>();
	DC2020.add(new TeamDC("Shikhar Dhawan",42,618,0));
	DC2020.add(new TeamDC("Shreyas iyer",27,519,0));
	DC2020.add(new TeamDC("Rishabh Pant",17,343,0));
	DC2020.add(new TeamDC("Prithvi shaw",25,228,0));
	DC2020.add(new TeamDC("Marcus Stoinis",17,352,0));
	DC2020.add(new TeamDC("Anrich Nortje",54,0,22));
	DC2020.add(new TeamDC("Axar Patel",20,0,9));
	DC2020.add(new TeamDC("Ravichandran Ashwin",41,0,13));
	DC2020.add(new TeamDC("Amit Mishra",22,0,7));
	DC2020.add(new TeamDC("Lalit yadav",61,0,3));
	System.out.println("Team 2");
	System.out.println("Team: "+TeamDC.team+"   Titles: "+TeamDC.titles);
for(TeamDC i :DC2020) {
	System.out.println("  player Name "+i.getName()+", jercey no: "+i.getJn()+", Runs: "+i.getRuns()+" wickets: "+i.getWickets());
}
List<TeamSRH>SRH2020=new LinkedList<>();
	SRH2020.add(new TeamSRH("david warner",9,548,0));
	SRH2020.add(new TeamSRH("Wriddhiman ",12,300,0));
	SRH2020.add(new TeamSRH("manish pandey ",54,354,0));
	SRH2020.add(new TeamSRH(" vijay shankar",67,354,0));
	SRH2020.add(new TeamSRH(" jony bairstow",51,254,0));
	SRH2020.add(new TeamSRH("rashid khan ",23,0,15));
	SRH2020.add(new TeamSRH(" jason holder",38,0,12));
	SRH2020.add(new TeamSRH("siddharth kaul ",29,0,10));
	SRH2020.add(new TeamSRH("T natraj ",16,0,9));
	SRH2020.add(new TeamSRH("Bhuvneshwar kumar ",36,0,6));
	System.out.println("Team 3");
	System.out.println("Team: "+TeamSRH.team+"   Titles: "+TeamSRH.titles);
for(TeamSRH i:SRH2020) {
	System.out.println("  player Name "+i.getName()+", jercey no: "+i.getJn()+", Runs: "+i.getRuns()+" wickets: "+i.getWickets());
}
List<TeamRCB>RCB2020=new LinkedList<>();
RCB2020.add(new TeamRCB("Virat kolhi",18,466,0));
RCB2020.add(new TeamRCB("Devdutt Padikkal",92,473,0));
RCB2020.add(new TeamRCB("AB de villiers",17,454,0));
RCB2020.add(new TeamRCB("Aaron Finch",5,268,0));
RCB2020.add(new TeamRCB("Shivam Dube",21,129,0));
RCB2020.add(new TeamRCB("yuzi  chahal",3,0,21));
RCB2020.add(new TeamRCB("Chris  Morris",13,0,11));
RCB2020.add(new TeamRCB("Mohammed  siraj",73,0,11));
RCB2020.add(new TeamRCB("Isuru  udana",81,0,8));
RCB2020.add(new TeamRCB("Washington  sundar",55,0,8));
System.out.println("Team 4");
System.out.println("Team: "+TeamRCB.team+"   Titles: "+TeamRCB.titles);
for(TeamRCB i:RCB2020) {
System.out.println("  player Name "+i.getName()+", jercey no: "+i.getJn()+", Runs: "+i.getRuns()+" wickets: "+i.getWickets());
}


	


	}}
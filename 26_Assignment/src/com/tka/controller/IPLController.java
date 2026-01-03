package com.tka.controller;

import java.util.ArrayList;
import java.util.List;

import com.tka.entity.Player;
import com.tka.service.IPLService;

public class IPLController {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 IPLService s=new IPLService();
		 List<Player>teamMI=s.getMITeam();
		 List<Player>teamRCB=s.getRCBTeam();
		 List<Player>teamGT=s.getGTTeam();
		 List<Player>teamPBSK=s.getPBSKTeam();
	
			//	for( Player tm:t) {
					
				// System.out.println( "Jersey no: "+tm.getJn()+" Name: "+tm.getName()+" Runs: "+tm.getRuns()+"  Wickets: "+tm.getWickets());
			
		//	}
		 Player.team="MI";
	     Player.titles=5;
		 System.out.print( "TEAM: "+Player.team+"  "); 
		 System.out.println("Titles: "+Player.titles);
		 for(Player team:teamMI) {
			if(team.getJn()==45) {
				System.out.println(team.getName());
				System.out.println("Crossed 6000 MI runs\nRohit Sharma Stand At Wankhede Stadium");
			}
			if(team.getJn()==63){
				System.out.println(team.getName());
				System.out.println(" Cap contender,scored 73* to seal playoff spot");
			}
			if(team.getJn()==33){
				System.out.println(team.getName());
				System.out.println("Captain of MI ");
			}
			
			if(team.getJn()==93){
				System.out.println(team.getName());
				System.out.println("I only believe in Jassi bhai ! ");
			}
		
			 System.out.println( "Jercey no: "+team.getJn()+" Name: "+team.getName()+" Runs: "+team.getRuns()+"  Wickets: "+team.getWickets());
		 }
		 
		 Player.team="RCB";
	     Player.titles=1;
		 System.out.print( "TEAM: "+Player.team+"  "); 
		 System.out.println("Titles: "+Player.titles);
		 for(Player team:teamRCB) {
			if(team.getJn()==18) {
				System.out.println(team.getName());
				System.out.println("Jersey no 18, winning IPL season 18");
			}
			if(team.getJn()==97){
				System.out.println(team.getName());
				System.out.println("Captain of RCB ");
			}
			 System.out.println( "Jercey no: "+team.getJn()+" Name: "+team.getName()+" Runs: "+team.getRuns()+"  Wickets: "+team.getWickets());
		 }
		 Player.team="GT";
	     Player.titles=1;
		 System.out.print( "TEAM: "+Player.team+"  "); 
		 System.out.println("Titles: "+Player.titles);
		 for(Player team:teamGT) {
			if(team.getJn()==7) {
				System.out.println(team.getName());
				System.out.println("Orange cap winner  ");
			}
			if(team.getJn()==55) {
				System.out.println(team.getName());
				System.out.println("Purule cap Champion  ");
			}
			if(team.getJn()==77){
				System.out.println(team.getName());
				System.out.println("Captain of GT ");
			}
			 System.out.println( "Jercey no: "+team.getJn()+" Name: "+team.getName()+" Runs: "+team.getRuns()+"  Wickets: "+team.getWickets());
		 }
		 Player.team="PBSK";
	     Player.titles=0;
		 System.out.print( "TEAM: "+Player.team+"  "); 
		 System.out.println("Titles: "+Player.titles);
		 for(Player team:teamPBSK) {
				if(team.getJn()==96){
					System.out.println(team.getName());
					System.out.println("Captain of PBSK ");
				}
			 System.out.println( "Jercey no: "+team.getJn()+" Name: "+team.getName()+" Runs: "+team.getRuns()+"  Wickets: "+team.getWickets());
		 }
	
	}
}

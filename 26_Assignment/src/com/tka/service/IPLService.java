package com.tka.service;

import java.util.List;

import com.tka.dau.IPLTeams;
import com.tka.entity.Player;

public class IPLService {

	public List<Player> getMITeam() {
		System.out.println(" In IPLService getMITeam()");
		IPLTeams i=new IPLTeams();
	  List<Player>team=	i.getMITeam();
		return team;		
	}

	public List<Player> getRCBTeam() {
		System.out.println(" In IPLService getRCBTeam()");
		IPLTeams i=new IPLTeams();
	  List<Player>team=	i.getRCBTeam();
		return team;		
	}

	public List<Player> getGTTeam() {
		System.out.println(" In IPLService getGTTeam()");
		IPLTeams i=new IPLTeams();
	  List<Player>team=	i.getGTTeam();
		return team;		
	}

	public List<Player> getPBSKTeam() {
		System.out.println(" In IPLService grtPBSK Team()");
		IPLTeams i=new IPLTeams();
	  List<Player>team=	i.getPBSKTeam();
		return team;		
	}
}

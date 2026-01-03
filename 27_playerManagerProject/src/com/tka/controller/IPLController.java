package com.tka.controller;

import java.util.List;

import com.tka.entity.Player;
import com.tka.service.IPLService;

public class IPLController {
	IPLService service = new IPLService();

	public List<Player> getAllPlayers() {
		return service.getAllPlayers();
	}

	public String addPlayer(Player p) {

		return service.addPlayer(p);
	}

	public String updatePlayer(Player p, int id) {

		return service.updatePlayer(p, id);
	}

	public Player  getPlayerById(int i) {
		
		return service.getPlayerById(i) ;
	}

	public String deletePlayer(int i) {
	
		return service.deletePlayer(i);
	}

	public List<Player> getAllPlayers(String team) {
	
		return service.getAllPlayers(team);
	}

	public void runScore() {
		service.runScore();
	}
	public void wicketsTaken() {
		service.wicketsTaken();
	}
	

}

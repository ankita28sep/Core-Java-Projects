package com.tka.service;

import java.util.ArrayList;
import java.util.List;

import com.tka.dao.IPLDao;
import com.tka.entity.Player;

public class IPLService {
	IPLDao dao = new IPLDao();

	public List<Player> getAllPlayers() {
		return dao.getAllPlayer();
	}
	public Player getPlayerById(int id) {
		return dao.getPlayerById(id);
	}

	public String addPlayer(Player p) {

		return dao.addPlayer(p);
	}

	public String updatePlayer(Player p, int id) {

		return dao.updatePlayer(p, id);
	}

	public String deletePlayer(int i) {

		return dao.deletePlayer(i);
	}

//================================================    FILTERING METHODS        ===================================================



	public List<Player> getAllPlayers(String team) {
		List<Player> allPlayers = this.getAllPlayers();
		List<Player> players = new ArrayList<>();
		for (Player p : allPlayers) {
			if (p.getTeam().equalsIgnoreCase(team)) {
				players.add(p);
			}
		}
		return players;
	}

	public void runScore() {
		List<Player> allPlayers = this.getAllPlayers();
		int runs = 0;
		String name = "";
		for (Player p : allPlayers) {
			if (p.getRuns() > runs) {
				runs = p.getRuns();
				name = p.getName();
			}
		}
		System.out.println(runs + " are the highest runs scored by " + name);
		for (Player p : allPlayers) {
			if (p.getRuns() < runs) {
				runs = p.getRuns();
				name = p.getName();
			}
		}
		System.out.println(runs + " are the lowest runs scored by " + name);
	}

	public void wicketsTaken() {
		List<Player> allPlayers = this.getAllPlayers();
		int wk = 0;
		String name = "";
		for (Player p : allPlayers) {
			if (p.getWickets() > wk) {
				wk = p.getWickets();
				name = p.getName();
			}
		}
		System.out.println(wk + " are the highest wickets taken by " + name);
		for (Player p : allPlayers) {
			if (p.getWickets() < wk) {
				wk = p.getWickets();
				name = p.getName();
			}
		}
		System.out.println(wk + " are the lowest wickets taken by " + name);
	}
}

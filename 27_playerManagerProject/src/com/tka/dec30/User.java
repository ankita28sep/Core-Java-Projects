package com.tka.dec30;

import com.tka.controller.IPLController;
import com.tka.entity.Player;

public class User {

	public static void main(String[] args) {
		IPLController controller = new IPLController();
		// 1--->get-player-by-id
	//	System.out.println(controller.getPlayerById(45));
		// 2--->get-all-players
		//System.out.println("All players:" + controller.getAllPlayers());
		// 3---> add-player
		// Player p = new Player(33, "Hardik", "MI", 20000, 540, "batsman");
		// System.out.println(controller.addPlayer( p));
		// 4---> to update player
		// System.out.println(controller.updatePlayer(p, 93));
		// 5---> to delete player
		// System.out.println(controller.deletePlayer(93));
		// 6--->get players by team
		// System.out.println(controller.getAllPlayers("mi"));
		// 7--->get Run score
		controller.runScore();
		// 8--->get wickets taken
		// controller.wicketsTaken();
		
	}

}

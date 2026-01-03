package com.tka.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.tka.entity.Player;
import com.tka.utility.SQLConnection;

public class IPLDao {
	private Player p = null;
	Connection conn = null;
	Statement st = null;
	PreparedStatement pstmt = null;
	ResultSet rs = null;
	// player by id
	public Player getPlayerById(int id) {
		List<Player> allPlayers = this.getAllPlayer();
		for (Player p : allPlayers) {
			if (p.getJn() == id) {
				return p;
			}
		}
		return null;
	}
	// get all player
	public List<Player> getAllPlayer() {
		List<Player> allPlayers = new ArrayList<>();
		String query = "SELECT * FROM player";
		try {
			conn = SQLConnection.getConnection();
			st = conn.createStatement();
			rs = st.executeQuery(query);
			while (rs.next()) {
				allPlayers.add(new Player(rs.getInt(1), rs.getString(2), rs.getString(3), rs.getInt(4), rs.getInt(5),
						rs.getString(6)));
				// System.out.println(p);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		SQLConnection.closeConnection(conn, st, rs);
		return allPlayers;
	}
	//add player
	public String addPlayer(Player p) {
		String query = "INSERT INTO player (jn,name,team,runs,wk,role) VALUES (?,?,?,?,?,?)";
		conn = SQLConnection.getConnection();
		try {
			pstmt = conn.prepareStatement(query);
			pstmt.setInt(1, p.getJn());
			pstmt.setString(2, p.getName());
			pstmt.setString(3, p.getTeam());
			pstmt.setInt(4, p.getRuns());
			pstmt.setInt(5, p.getWickets());
			pstmt.setString(6, p.getRole());
			int rows = pstmt.executeUpdate();
			if (rows > 0) {
				return " player " + p.getName() + " inserted successfully";
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		SQLConnection.closeConnection(conn, pstmt);
		return "player insertion failed";
	}
	//update player
	public String updatePlayer(Player p, int id) {
		Player player = this.getPlayerById(id);
		if (player == null) {
			return "player with id " + id + " doesn't exists in database";
		}
		String query = "UPDATE player SET name=? WHERE jn=?";
		conn = SQLConnection.getConnection();
		try {
			pstmt = conn.prepareStatement(query);

			pstmt.setString(1, p.getName());
			// pstmt.setInt(2, p.getWickets());
			pstmt.setInt(2, id);
			int rows = pstmt.executeUpdate();
			if (rows > 0) {
				return "player updated successfully";
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		SQLConnection.closeConnection(conn, pstmt);
		return "Player updation failed";
	}
	//delete player
	public String deletePlayer(int i) {
		Player player = this.getPlayerById(i);
		if (player == null) {
			return "player with id " + i + " doesn't exists in database";
		}
		String query = "DELETE FROM player WHERE jn=?";
		conn = SQLConnection.getConnection();
		try {
			pstmt = conn.prepareStatement(query);
			pstmt.setInt(1, i);
			int rows = pstmt.executeUpdate();
			if (rows > 0) {
				return "player deleted successfully";
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		SQLConnection.closeConnection(conn, pstmt);
		return "deletion operation failed";
	}
}

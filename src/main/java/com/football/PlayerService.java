package com.football;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

// Μέθοδος που διαχειρίζεται τις πράξεις CRUD για την οντότητα Player
public class PlayerService {

    public void addPlayer(Player player) {
        String sql = "INSERT INTO players (name, birth_date, nationality, height_cm, weight_kg, foot, position, current_team_id) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        //Δημιουργεί σύνεση με τη βάση δεδομέων μέσω της μεθόδου getConnectio() της DatabaseManager
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, player.getName());
            stmt.setDate(2, Date.valueOf(player.getBirthDate()));
            stmt.setString(3, player.getNationality());
            stmt.setInt(4, player.getHeightCm());
            stmt.setInt(5, player.getWeightKg());
            stmt.setString(6, player.getFoot());
            stmt.setString(7, player.getPosition());
            stmt.setInt(8, player.getCurrentTeamId());
            stmt.executeUpdate();

            System.out.println("✅ Παίκτης προστέθηκε.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<Player> getAllPlayers() {
        List<Player> players = new ArrayList<>();
        String sql = "SELECT * FROM players ORDER BY id";

        try (Connection conn = DatabaseManager.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            //Για κάθε γραμμή, δημιουργείται αντικείμενο Player και προστίθεται στη λίστα
            while (rs.next()) {
                Player p = new Player(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getDate("birth_date").toLocalDate(),
                        rs.getString("nationality"),
                        rs.getInt("height_cm"),
                        rs.getInt("weight_kg"),
                        rs.getString("foot"),
                        rs.getString("position"),
                        rs.getInt("current_team_id")
                );
                players.add(p);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return players;
    }

    public void updatePlayer(Player player) {
        String sql = "UPDATE players SET name=?, birth_date=?, nationality=?, height_cm=?, weight_kg=?, foot=?, position=?, current_team_id=? WHERE id=?";

        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, player.getName());
            stmt.setDate(2, Date.valueOf(player.getBirthDate()));
            stmt.setString(3, player.getNationality());
            stmt.setInt(4, player.getHeightCm());
            stmt.setInt(5, player.getWeightKg());
            stmt.setString(6, player.getFoot());
            stmt.setString(7, player.getPosition());
            stmt.setInt(8, player.getCurrentTeamId());
            stmt.setInt(9, player.getId());

            int rows = stmt.executeUpdate();
            //Αν έγινε η αλλαγη
            if (rows > 0) {
                System.out.println("✅ Παίκτης ενημερώθηκε.");
                //Αλλιώς rows = 0 αρα δεν άλλαξε τ'ιποτα
            } else {
                System.out.println("⚠ Παίκτης με id " + player.getId() + " δεν βρέθηκε.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deletePlayer(int id) {
        String sql = "DELETE FROM players WHERE id=?";

        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            int rows = stmt.executeUpdate();
            if (rows > 0) {
                System.out.println("✅ Παίκτης διαγράφηκε.");
            } else {
                System.out.println("⚠ Παίκτης με id " + id + " δεν βρέθηκε.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<Player> getPlayersByName(String keyword) {
        List<Player> players = new ArrayList<>();
        String sql = "SELECT * FROM players WHERE LOWER(name) LIKE ?";

        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, "%" + keyword.toLowerCase() + "%");
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Player p = new Player(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getDate("birth_date").toLocalDate(),
                        rs.getString("nationality"),
                        rs.getInt("height_cm"),
                        rs.getInt("weight_kg"),
                        rs.getString("foot"),
                        rs.getString("position"),
                        rs.getInt("current_team_id")
                );
                players.add(p);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return players;
    }
}
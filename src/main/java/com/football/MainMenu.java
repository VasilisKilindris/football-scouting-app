package com.football;


import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

//Κλάση που διαχειρίζεται το διαδραστικό μενού της εφαρμογής
public class MainMenu {

    //Δημιουργία αντικειμένων υπηρεσιών για παίκτες και views
    private final PlayerService playerService = new PlayerService();
    private final ViewService viewService = new ViewService();
    private final Scanner scanner = new Scanner(System.in);

    //Κεντρική μέθοδος που εμφανίζει το μενού και χειρίζεται τις επιλογές χρήστη
    public void start() {
        while (true) {
            //Εκτύπωση μενού επιλογών
            System.out.println("\n---- Football Scouting App ----");
            System.out.println("1. Προβολή παικτών");
            System.out.println("2. Προσθήκη παίκτη");
            System.out.println("3. Ενημέρωση παίκτη");
            System.out.println("4. Διαγραφή παίκτη");
            System.out.println("5. Αναζήτηση παίκτη (όνομα)");
            System.out.println("6. Προβολή View: player_full_profile");
            System.out.println("7. Προβολή View: player_per_position_average_height");
            System.out.println("8. Προβολή View: top_transfers");
            System.out.println("10. Προβολή συμβολαίων παικτών");
            System.out.println("11. Προβολή attributes παίκτη (ID)");
            System.out.println("12. Αναζήτηση με ηλικία, θέση και πόδι");
            System.out.println("0. Έξοδος");
            System.out.print("Επιλογή: ");
            int choice = Integer.parseInt(scanner.nextLine());

            //Επιλογή λειτουργίας βάσει εισόδου χρήστη
            switch (choice) {
                case 1 -> showAllPlayers();                 
                case 2 -> addPlayer();                      
                case 3 -> updatePlayer();                   
                case 4 -> deletePlayer();                   
                case 5 -> searchPlayers();                  
                case 6 -> viewService.showView("player_full_profile");
                case 7 -> viewService.showView("player_per_position_average_height");
                case 8 -> viewService.showView("top_transfers");
                case 10 -> showContracts();                
                case 11 -> showAttributes();                
                case 12 -> searchByAgePositionFoot();       
                case 0 -> {                                 
                    System.out.println("👋 Αντίο!");
                    return;
                }
                default -> System.out.println("❗ Μη έγκυρη επιλογή.");
            }
        }
    }

    //Προβολή όλων των παικτών από τη βάση με χρηση της playerService
    private void showAllPlayers() {
        List<Player> players = playerService.getAllPlayers();
        for (Player p : players) {
            System.out.printf("[%d] %s (%s) - %s%n", p.getId(), p.getName(), p.getNationality(), p.getPosition());
        }
    }

    //Προσθήκη νέου παίκτη από είσοδο χρήστη
    private void addPlayer() {
        System.out.print("Όνομα: ");
        String name = scanner.nextLine();
        System.out.print("Ημ/νία γέννησης (YYYY-MM-DD): ");
        LocalDate birth = LocalDate.parse(scanner.nextLine());
        System.out.print("Εθνικότητα: ");
        String nat = scanner.nextLine();
        System.out.print("Ύψος: ");
        int height = Integer.parseInt(scanner.nextLine());
        System.out.print("Βάρος: ");
        int weight = Integer.parseInt(scanner.nextLine());
        System.out.print("Πόδι (Right/Left): ");
        String foot = scanner.nextLine();
        System.out.print("Θέση: ");
        String pos = scanner.nextLine();
        System.out.print("ID Ομάδας: ");
        int teamId = Integer.parseInt(scanner.nextLine());

        Player p = new Player(name, birth, nat, height, weight, foot, pos, teamId);
        playerService.addPlayer(p);
    }

    //Ενημέρωση στοιχείων παίκτη
    private void updatePlayer() {
        System.out.print("ID παίκτη προς ενημέρωση: ");
        int id = Integer.parseInt(scanner.nextLine());

        System.out.print("Νέο όνομα: ");
        String name = scanner.nextLine();
        System.out.print("Ημ/νία γέννησης (YYYY-MM-DD): ");
        LocalDate birth = LocalDate.parse(scanner.nextLine());
        System.out.print("Εθνικότητα: ");
        String nat = scanner.nextLine();
        System.out.print("Ύψος: ");
        int height = Integer.parseInt(scanner.nextLine());
        System.out.print("Βάρος: ");
        int weight = Integer.parseInt(scanner.nextLine());
        System.out.print("Πόδι (Right/Left): ");
        String foot = scanner.nextLine();
        System.out.print("Θέση: ");
        String pos = scanner.nextLine();
        System.out.print("ID Ομάδας: ");
        int teamId = Integer.parseInt(scanner.nextLine());

        Player p = new Player(id, name, birth, nat, height, weight, foot, pos, teamId);
        playerService.updatePlayer(p);
    }

    //Διαγραφή παίκτη βάσει ID
    private void deletePlayer() {
        System.out.print("ID παίκτη προς διαγραφή: ");
        int id = Integer.parseInt(scanner.nextLine());
        playerService.deletePlayer(id);
    }

    //Αναζήτηση παίκτη με βάση λέξη-κλειδί (όνομα)
    private void searchPlayers() {
        System.out.print("Αναζήτηση ονόματος: ");
        String keyword = scanner.nextLine();
        List<Player> players = playerService.getPlayersByName(keyword);
        for (Player p : players) {
            System.out.printf("[%d] %s (%s) - %s%n", p.getId(), p.getName(), p.getNationality(), p.getPosition());
        }
    }

    //Προβολή συμβολαίων όλων των παικτών
    private void showContracts() {
        String sql = """
            SELECT p.name, t.name AS team, c.salary_million, c.contract_start, c.contract_end
            FROM contracts c
            JOIN players p ON c.player_id = p.id
            JOIN teams t ON c.team_id = t.id
            ORDER BY p.name;
        """;
        try (Connection conn = DatabaseManager.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                System.out.printf("👤 %s | 🏟 %s | 💶 %.2fM | %s → %s%n",
                    rs.getString("name"),
                    rs.getString("team"),
                    rs.getDouble("salary_million"),
                    rs.getDate("contract_start"),
                    rs.getDate("contract_end"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    //Προβολή αγωνιστικών χαρακτηριστικών παίκτη
    private void showAttributes() {
        System.out.print("🔢 Δώσε ID παίκτη: ");
        String input = scanner.nextLine().trim();

        try {
            int playerId = Integer.parseInt(input);

            String sql = """
                SELECT p.name, a.pace, a.shooting, a.passing, a.dribbling, a.defending, a.physicality
                FROM player_attributes a
                JOIN players p ON a.player_id = p.id
                WHERE p.id = """ + playerId;

            try (Connection conn = DatabaseManager.getConnection();
                 Statement stmt = conn.createStatement();
                 ResultSet rs = stmt.executeQuery(sql)) {

                if (rs.next()) {
                    System.out.printf("👤 Παίκτης: %s%n", rs.getString("name"));
                    System.out.printf("⚡ Pace: %d%n", rs.getInt("pace"));
                    System.out.printf("🎯 Shooting: %d%n", rs.getInt("shooting"));
                    System.out.printf("📐 Passing: %d%n", rs.getInt("passing"));
                    System.out.printf("🤹 Dribbling: %d%n", rs.getInt("dribbling"));
                    System.out.printf("🛡 Defending: %d%n", rs.getInt("defending"));
                    System.out.printf("💪 Physicality: %d%n", rs.getInt("physicality"));
                } else {
                    System.out.println("⚠️ Δεν βρέθηκε παίκτης με αυτό το ID ή δεν έχει attributes.");
                }

            }

        } catch (NumberFormatException e) {
            System.out.println("❌ Μη έγκυρο ID.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    //Δυναμική αναζήτηση παικτών με βάση φίλτρα: ηλικία, θέση, πόδι
    private void searchByAgePositionFoot() {
        System.out.print("Ελάχιστη ηλικία (ή Enter για καμία): ");
        String minAgeInput = scanner.nextLine().trim();

        System.out.print("Μέγιστη ηλικία (ή Enter για καμία): ");
        String maxAgeInput = scanner.nextLine().trim();

        System.out.print("Θέση (π.χ. Forward, ή Enter για όλα): ");
        String position = scanner.nextLine().trim();

        System.out.print("Πόδι (Right / Left ή Enter για όλα): ");
        String foot = scanner.nextLine().trim();

        //SQL με where clauses δυναμικά οπου με την εισαγωγή δεδομένων προστέθονται φίλτρα/sql εντολές
        String sql = "SELECT *, EXTRACT(YEAR FROM AGE(birth_date)) AS age FROM players WHERE 1=1";

        if (!minAgeInput.isBlank()) {
            int minAge = Integer.parseInt(minAgeInput);
            sql += " AND EXTRACT(YEAR FROM AGE(birth_date)) >= " + minAge;
        }

        if (!maxAgeInput.isBlank()) {
            int maxAge = Integer.parseInt(maxAgeInput);
            sql += " AND EXTRACT(YEAR FROM AGE(birth_date)) <= " + maxAge;
        }

        if (!position.isBlank()) {
            sql += " AND LOWER(position) = LOWER('" + position + "')";
        }

        if (!foot.isBlank()) {
            sql += " AND LOWER(foot) = LOWER('" + foot + "')";
        }

        sql += " ORDER BY name";

        try (Connection conn = DatabaseManager.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            boolean found = false;
            while (rs.next()) {
                found = true;
                System.out.printf("👤 %s | Ηλικία: %d | Θέση: %s | Πόδι: %s%n",
                        rs.getString("name"),
                        rs.getInt("age"),
                        rs.getString("position"),
                        rs.getString("foot"));
            }

            if (!found) {
                System.out.println("⚠️ Δεν βρέθηκαν παίκτες με αυτά τα κριτήρια.");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
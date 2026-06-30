package com.football;

import java.sql.*;

public class ViewService {

    public void showView(String viewName) {
        //Δημιουργία SQL εντολής για ανάκτηση όλων των εγγραφών από το view
        String sql = "SELECT * FROM " + viewName;

        try (Connection conn = DatabaseManager.getConnection(); //Σύνδεση με βάση
             Statement stmt = conn.createStatement();  //Δημιουργία SQL statement
             ResultSet rs = stmt.executeQuery(sql)) { // Εκτέλεση ερωτήματος SELECT

            //Παίρνει τα metadata του αποτελέσματος, δηλαδή τις στήλες
            ResultSetMetaData meta = rs.getMetaData();
            int columnCount = meta.getColumnCount();

            System.out.println("📊 View: " + viewName);
            //Διατρέχει κάθε γραμμή του αποτελέσματος
            while (rs.next()) {
                for (int i = 1; i <= columnCount; i++) {
                    //Εκτύπωση ονόματος στήλης και τιμής στήλης, διαχωρισμένα με |
                    System.out.print(meta.getColumnLabel(i) + ": " + rs.getString(i) + " | ");
                }
                System.out.println();
            }

        } catch (SQLException e) {
            System.out.println("❌ Σφάλμα στην προβολή: " + viewName);
            e.printStackTrace();
        }
    }
}

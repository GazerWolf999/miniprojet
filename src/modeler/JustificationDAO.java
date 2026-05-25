package modeler;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class JustificationDAO {

    public boolean saveJustification(String nom, String prenom, String motif, String certificat, String date) {

        String sql = "INSERT INTO justification(nom, prenom, motif, certificat, date_justification) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, nom);
            ps.setString(2, prenom);
            ps.setString(3, motif);
            ps.setString(4, certificat);
            ps.setString(5, date);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}

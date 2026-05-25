package modeler;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class AbsenceDAO {

    public boolean addAbsence(int studentId, String classe, String matiere, String date, String heure, boolean absent) {
        String sql = "INSERT INTO absence(id_etudiant, classe, matiere, date_absence, heure_absence, absent) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, studentId);     // id_etudiant
            ps.setString(2, classe);
            ps.setString(3, matiere);
            ps.setString(4, date);
            ps.setString(5, heure);
            ps.setBoolean(6, absent);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
}

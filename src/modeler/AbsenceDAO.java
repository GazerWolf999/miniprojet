package modeler;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class AbsenceDAO {

    // Méthode principale appelée depuis AbsenceController
    public boolean addAbsence(int idEtudiant, String classe, String matiere,
                              String date, String heure, boolean absent) {

        if (!absent) {
            return true; // si non absent → rien à enregistrer
        }

        try (Connection con = DatabaseConnection.getConnection()) {

            // 1️⃣ Vérifier si une ligne existe déjà
            String checkSql = "SELECT nombre_absences FROM absence WHERE id_etudiant=? AND matiere=?";
            PreparedStatement psCheck = con.prepareStatement(checkSql);
            psCheck.setInt(1, idEtudiant);
            psCheck.setString(2, matiere);
            ResultSet rs = psCheck.executeQuery();

            int nbrAbs = 0;

            if (rs.next()) {
                // --- Étudiant a déjà des absences pour cette matière ---
                nbrAbs = rs.getInt("nombre_absences") + 1;

                int maxAbs = getAbsencesAutorisees(matiere, con);
                String etat = (nbrAbs <= maxAbs) ? "normale" : "éliminé";

                String updateSql = "UPDATE absence SET date_absence=?, heure_absence=?, nombre_absences=?, etat=? "
                                 + "WHERE id_etudiant=? AND matiere=?";
                PreparedStatement psUpdate = con.prepareStatement(updateSql);
                psUpdate.setString(1, date);
                psUpdate.setString(2, heure);
                psUpdate.setInt(3, nbrAbs);
                psUpdate.setString(4, etat);
                psUpdate.setInt(5, idEtudiant);
                psUpdate.setString(6, matiere);

                return psUpdate.executeUpdate() > 0;

            } else {
                // --- Première absence de l'étudiant dans cette matière ---
                nbrAbs = 1;

                int maxAbs = getAbsencesAutorisees(matiere, con);
                String etat = (nbrAbs <= maxAbs) ? "normale" : "éliminé";

                String insertSql = "INSERT INTO absence(id_etudiant, classe, matiere, date_absence, heure_absence, nombre_absences, etat) "
                                 + "VALUES(?,?,?,?,?,?,?)";
                PreparedStatement psInsert = con.prepareStatement(insertSql);
                psInsert.setInt(1, idEtudiant);
                psInsert.setString(2, classe);
                psInsert.setString(3, matiere);
                psInsert.setString(4, date);
                psInsert.setString(5, heure);
                psInsert.setInt(6, nbrAbs);
                psInsert.setString(7, etat);

                return psInsert.executeUpdate() > 0;
            }

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // Récupérer le nombre d'absences autorisées dans la table matiere
    private int getAbsencesAutorisees(String matiere, Connection con) {
        try {
            String sql = "SELECT absences FROM matiere WHERE nom=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, matiere);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt("absences");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0; // si problème → retour 0
    }
}

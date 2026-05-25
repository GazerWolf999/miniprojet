package modeler;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MatiereDAO {

  
    public boolean ajouterMatiere(Matiere m) {
        String sql = "INSERT INTO matiere (id, nom, specialite, coefficient, heures, absences, enseignant) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, m.getId());
            ps.setString(2, m.getNom());
            ps.setString(3, m.getSpecialite());
            ps.setInt(4, m.getCoefficient());
            ps.setInt(5, m.getHeures());
            ps.setInt(6, m.getAbsences());
            ps.setString(7, m.getEnseignant());

            int rows = ps.executeUpdate();
            return rows > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

  
    public boolean modifierMatiere(Matiere m) {
        String sql = "UPDATE matiere SET nom=?, specialite=?, coefficient=?, heures=?, absences=?, enseignant=? WHERE id=?";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, m.getNom());
            ps.setString(2, m.getSpecialite());
            ps.setInt(3, m.getCoefficient());
            ps.setInt(4, m.getHeures());
            ps.setInt(5, m.getAbsences());
            ps.setString(6, m.getEnseignant());
            ps.setInt(7, m.getId());

            int rows = ps.executeUpdate();
            return rows > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }


    public boolean supprimerMatiere(int id) {
        String sql = "DELETE FROM matiere WHERE id=?";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            int rows = ps.executeUpdate();
            return rows > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }


    public List<Matiere> getAllMatieres() {
        List<Matiere> matieres = new ArrayList<>();
        String sql = "SELECT * FROM matiere";

        try (Connection con = DatabaseConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Matiere m = new Matiere(
                        rs.getInt("id"),
                        rs.getString("nom"),
                        rs.getString("specialite"),
                        rs.getInt("coefficient"),
                        rs.getInt("heures"),
                        rs.getInt("absences"),
                        rs.getString("enseignant")
                );
                matieres.add(m);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return matieres;
    }

    public Matiere getMatiereById(int id) {
        String sql = "SELECT * FROM matiere WHERE id=?";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new Matiere(
                        rs.getInt("id"),
                        rs.getString("nom"),
                        rs.getString("specialite"),
                        rs.getInt("coefficient"),
                        rs.getInt("heures"),
                        rs.getInt("absences"),
                        rs.getString("enseignant")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}

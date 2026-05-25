package controller;

import miniprojet.MatiereView;
import modeler.Matiere;
import modeler.MatiereDAO;

import javax.swing.*;
import java.util.List;

public class MatiereController {

    private MatiereView view;
    private MatiereDAO dao;
    public static AbsenceController absenceController; // ⚡ Référence statique pour rafraîchir

    public MatiereController(MatiereView view) {
        this.view = view;
        this.dao = new MatiereDAO();

        chargerTable(); // Charger les matières au démarrage

        // Actions des boutons
        view.btnAjouter.addActionListener(e -> ajouterMatiere());
        view.btnModifier.addActionListener(e -> modifierMatiere());
        view.btnSupprimer.addActionListener(e -> supprimerMatiere());
        view.btnRechercher.addActionListener(e -> rechercherMatiere());

        view.table.getSelectionModel().addListSelectionListener(e -> remplirChamps());
    }

    private void chargerTable() {
        view.model.setRowCount(0);
        List<Matiere> matieres = dao.getAllMatieres();
        for (Matiere m : matieres) {
            view.model.addRow(new Object[]{
                    m.getId(),
                    m.getNom(),
                    m.getSpecialite(),
                    m.getCoefficient(),
                    m.getHeures(),
                    m.getAbsences(),
                    m.getEnseignant()
            });
        }
    }

    private void ajouterMatiere() {
        try {
            Matiere m = new Matiere(
                    Integer.parseInt(view.txtId.getText()),
                    view.txtNom.getText(),
                    view.comboSpecialite.getSelectedItem().toString(),
                    Integer.parseInt(view.txtCoeff.getText()),
                    Integer.parseInt(view.txtHeures.getText()),
                    Integer.parseInt(view.txtAbsences.getText()),
                    view.comboEnseignant.getSelectedItem().toString()
            );

            if (dao.ajouterMatiere(m)) {
                chargerTable();
                JOptionPane.showMessageDialog(view, "Matière ajoutée avec succès 🎉");

                // ⚡ Rafraîchir les matières dans AbsenceController si existant
                if (absenceController != null) {
                    absenceController.refreshMatieres();
                }

            } else {
                JOptionPane.showMessageDialog(view, "Erreur lors de l'ajout ! (Vérifiez l'ID)");
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(view, "Vérifiez les champs numériques !");
        }
    }

    private void modifierMatiere() {
        int row = view.table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(view, "Sélectionnez une matière !");
            return;
        }

        try {
            Matiere m = new Matiere(
                    Integer.parseInt(view.txtId.getText()),
                    view.txtNom.getText(),
                    view.comboSpecialite.getSelectedItem().toString(),
                    Integer.parseInt(view.txtCoeff.getText()),
                    Integer.parseInt(view.txtHeures.getText()),
                    Integer.parseInt(view.txtAbsences.getText()),
                    view.comboEnseignant.getSelectedItem().toString()
            );

            if (dao.modifierMatiere(m)) {
                chargerTable();
                JOptionPane.showMessageDialog(view, "Matière modifiée ✔️");

                // ⚡ Rafraîchir les matières dans AbsenceController
                if (absenceController != null) {
                    absenceController.refreshMatieres();
                }

            } else {
                JOptionPane.showMessageDialog(view, "Erreur lors de la modification !");
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(view, "Vérifiez les champs numériques !");
        }
    }

    private void supprimerMatiere() {
        int row = view.table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(view, "Sélectionnez une ligne !");
            return;
        }

        int id = (int) view.model.getValueAt(row, 0);
        if (dao.supprimerMatiere(id)) {
            chargerTable();
            JOptionPane.showMessageDialog(view, "Matière supprimée ❌");

            if (absenceController != null) {
                absenceController.refreshMatieres();
            }

        } else {
            JOptionPane.showMessageDialog(view, "Erreur lors de la suppression !");
        }
    }

    private void rechercherMatiere() {
        try {
            int id = Integer.parseInt(view.txtId.getText());
            Matiere m = dao.getMatiereById(id);
            if (m != null) {
                view.model.setRowCount(0);
                view.model.addRow(new Object[]{
                        m.getId(),
                        m.getNom(),
                        m.getSpecialite(),
                        m.getCoefficient(),
                        m.getHeures(),
                        m.getAbsences(),
                        m.getEnseignant()
                });
                JOptionPane.showMessageDialog(view, "Matière trouvée ✔️");
            } else {
                JOptionPane.showMessageDialog(view, "Aucune matière trouvée !");
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(view, "Entrez un ID valide !");
        }
    }

    private void remplirChamps() {
        int row = view.table.getSelectedRow();
        if (row != -1) {
            view.txtId.setText(view.model.getValueAt(row, 0).toString());
            view.txtNom.setText(view.model.getValueAt(row, 1).toString());
            view.comboSpecialite.setSelectedItem(view.model.getValueAt(row, 2));
            view.txtCoeff.setText(view.model.getValueAt(row, 3).toString());
            view.txtHeures.setText(view.model.getValueAt(row, 4).toString());
            view.txtAbsences.setText(view.model.getValueAt(row, 5).toString());
            view.comboEnseignant.setSelectedItem(view.model.getValueAt(row, 6));
        }
    }

    public static void main(String[] args) {
        MatiereView view = new MatiereView();
        new MatiereController(view);

        // ⚡ Créer AbsenceController pour tester (facultatif)
        // AbsenceView absenceView = new AbsenceView();
        // absenceController = new AbsenceController(absenceView);
    }
}

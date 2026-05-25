package controller;

import miniprojet.JustificationView;
import miniprojet.validation;
import modeler.JustificationDAO;

import javax.swing.*;
import java.io.File;

public class JustificationController {

    private JustificationView view;
    private validation validationView;
    private JustificationDAO justificationDAO;

    public JustificationController() {

        view = new JustificationView();
        validationView = new validation();
        justificationDAO = new JustificationDAO();

        view.setVisible(true);

        // Envoyer la justification vers la table de validation
        view.btnAdd.addActionListener(e -> envoyerJustification());

        // Action du bouton Valider pour enregistrer dans la base
        validationView.setValidationAction(e -> validerLigne());
    }

    // Envoyer une justification de JustificationView vers la table
    private void envoyerJustification() {

        String nom = view.txtNom.getText().trim();
        String prenom = view.txtPrenom.getText().trim();
        String motif = view.txtMotif.getText().trim();
        String date = view.txtDate.getText().trim();
        File certificat = view.getSelectedFile();

        if (nom.isEmpty() || prenom.isEmpty() || motif.isEmpty() || date.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Veuillez remplir tous les champs !");
            return;
        }

        // Ajouter une ligne dans la table de validation
        validationView.tableModel.addRow(new Object[]{
                nom,
                prenom,
                motif,
                certificat != null ? certificat.getName() : "Aucun",
                date
        });

        // Afficher la fenêtre de validation si elle n'est pas visible
        if (!validationView.isVisible()) {
            validationView.setVisible(true);
        }

        // Réinitialiser le formulaire
        view.txtNom.setText("");
        view.txtPrenom.setText("");
        view.txtMotif.setText("");
        view.txtDate.setValue(new java.util.Date());
        view.setSelectedFile(null);

        JOptionPane.showMessageDialog(view, "Justification envoyée !");
    }

    // Valider la ligne sélectionnée et l'enregistrer dans la base
    private void validerLigne() {

        int row = validationView.table.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(validationView, "Veuillez sélectionner une ligne !");
            return;
        }

        String nom = validationView.tableModel.getValueAt(row, 0).toString();
        String prenom = validationView.tableModel.getValueAt(row, 1).toString();
        String motif = validationView.tableModel.getValueAt(row, 2).toString();
        String certificat = validationView.tableModel.getValueAt(row, 3).toString();
        String date = validationView.tableModel.getValueAt(row, 4).toString();

        boolean saved = justificationDAO.saveJustification(nom, prenom, motif, certificat, date);

        if (saved) {
            JOptionPane.showMessageDialog(validationView, "Justification enregistrée dans la base !");
            validationView.tableModel.removeRow(row); // Supprimer ligne validée
        } else {
            JOptionPane.showMessageDialog(validationView, "Erreur : le stockage a échoué !");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(JustificationController::new);
    }
}

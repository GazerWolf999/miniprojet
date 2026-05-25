package controller;

import miniprojet.gestionetudiant;
import modeler.Student;
import modeler.StudentDAO;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class StudentController {

    private gestionetudiant view;
    private DefaultTableModel tableModel;
    private StudentDAO dao; 

    public StudentController(gestionetudiant view) {
        this.view = view;
        this.dao = new StudentDAO();

        tableModel = new DefaultTableModel(new Object[]{"ID", "Nom", "Prénom", "Classe"}, 0);
        view.table.setModel(tableModel);


        view.btnAjouter.addActionListener(e -> {
            int id = Integer.parseInt(view.txtId.getText());
            String nom = view.txtNom.getText();
            String prenom = view.txtPrenom.getText();
            String classe = view.txtClasse.getText();

            Student s = new Student(id, nom, prenom, classe);

            if (dao.insert(s)) {
                tableModel.addRow(new Object[]{id, nom, prenom, classe});
                JOptionPane.showMessageDialog(view, "Étudiant ajouté dans la base !");
            } else {
                JOptionPane.showMessageDialog(view, "Erreur lors de l'ajout !");
            }
        });

   
        view.btnSupprimer.addActionListener(e -> {
            int row = view.table.getSelectedRow();
            if (row > -1) {
                int id = Integer.parseInt(tableModel.getValueAt(row, 0).toString());

                if (dao.delete(id)) {
                    tableModel.removeRow(row);
                    JOptionPane.showMessageDialog(view, "Étudiant supprimé !");
                } else {
                    JOptionPane.showMessageDialog(view, "Erreur lors de la suppression !");
                }
            } else {
                JOptionPane.showMessageDialog(view, "Sélectionnez une ligne !");
            }
        });

      
        view.btnModifier.addActionListener(e -> {
            int row = view.table.getSelectedRow();
            if (row >= 0) {
                int id = Integer.parseInt(view.txtId.getText());
                String nom = view.txtNom.getText();
                String prenom = view.txtPrenom.getText();
                String classe = view.txtClasse.getText();

                Student s = new Student(id, nom, prenom, classe);

                if (dao.update(s)) {
                    tableModel.setValueAt(nom, row, 1);
                    tableModel.setValueAt(prenom, row, 2);
                    tableModel.setValueAt(classe, row, 3);
                    JOptionPane.showMessageDialog(view, "Étudiant modifié !");
                } else {
                    JOptionPane.showMessageDialog(view, "Erreur lors de la modification !");
                }
            } else {
                JOptionPane.showMessageDialog(view, "Sélectionnez une ligne !");
            }
        });

      
        view.btnRechercher.addActionListener(e -> {
            int id = Integer.parseInt(view.txtId.getText());
            Student s = dao.findById(id);

            if (s != null) {
                view.txtNom.setText(s.getNom());
                view.txtPrenom.setText(s.getPrenom());
                view.txtClasse.setText(s.getClasse());
                JOptionPane.showMessageDialog(view, "Étudiant trouvé !");
            } else {
                JOptionPane.showMessageDialog(view, "Étudiant introuvable !");
            }
        });
    }
}

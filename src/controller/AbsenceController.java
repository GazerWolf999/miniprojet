package controller;

import miniprojet.AbsenceView;
import modeler.AbsenceDAO;
import modeler.MatiereDAO;
import modeler.Student;
import modeler.StudentDAO;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

public class AbsenceController {

    private AbsenceView view;
    private MatiereDAO matiereDAO;
    private StudentDAO studentDAO;
    private AbsenceDAO absenceDAO;

    public AbsenceController(AbsenceView view) {
        this.view = view;
        this.matiereDAO = new MatiereDAO();
        this.studentDAO = new StudentDAO();
        this.absenceDAO = new AbsenceDAO();

        loadClasses();
        refreshMatieres(); // now public, safe to call from MatiereController
        addListeners();
    }

    // Charger les classes dans le comboBox
    private void loadClasses() {
        view.comboClasse.removeAllItems();
        List<String> classes = studentDAO.getAllClasses();
        for (String c : classes) {
            view.comboClasse.addItem(c);
        }
        if (view.comboClasse.getItemCount() > 0) {
            view.comboClasse.setSelectedIndex(0);
            loadEtudiants((String) view.comboClasse.getSelectedItem());
        }
    }

    // Charger les matières — maintenant public pour MatiereController
    public void refreshMatieres() {
        view.comboMatiere.removeAllItems();
        matiereDAO.getAllMatieres().forEach(m -> view.comboMatiere.addItem(m.getNom()));
    }

    // Charger les étudiants d'une classe dans le tableau avec ID caché
    private void loadEtudiants(String classe) {
        List<Student> students = studentDAO.getStudentsByClasse(classe);

        DefaultTableModel model = new DefaultTableModel(
                new Object[]{"ID", "Étudiant", "Absent"}, 0
        ) {
            @Override
            public Class<?> getColumnClass(int columnIndex) {
                return (columnIndex == 2) ? Boolean.class : Object.class;
            }

            @Override
            public boolean isCellEditable(int row, int column) {
                return column == 2; // Seule la colonne "Absent" est modifiable
            }
        };

        for (Student s : students) {
            model.addRow(new Object[]{s.getId(), s.getNom() + " " + s.getPrenom(), false});
        }

        view.table.setModel(model);

        // Cacher la colonne ID
        view.table.getColumnModel().getColumn(0).setMinWidth(0);
        view.table.getColumnModel().getColumn(0).setMaxWidth(0);
    }

    // Ajouter les listeners
    private void addListeners() {
        view.comboClasse.addActionListener(e -> {
            String classe = (String) view.comboClasse.getSelectedItem();
            if (classe != null) loadEtudiants(classe);
        });

        view.btnEnregistrer.addActionListener(e -> saveAbsences());
    }

    // Enregistrer les absences dans la base avec conversion de la date
    private void saveAbsences() {
        DefaultTableModel model = (DefaultTableModel) view.table.getModel();
        String classe = (String) view.comboClasse.getSelectedItem();
        String matiere = (String) view.comboMatiere.getSelectedItem();
        String dateInput = view.txtDate.getText();  // format "dd/MM/yyyy"
        String heure = view.txtHeure.getText();

        boolean success = true;

        try {
            // Conversion vers format SQL "yyyy-MM-dd"
            Date utilDate = new SimpleDateFormat("dd/MM/yyyy").parse(dateInput);
            String dateSQL = new java.sql.Date(utilDate.getTime()).toString();

            for (int i = 0; i < model.getRowCount(); i++) {
                int studentId = (int) model.getValueAt(i, 0); // ID caché
                boolean absent = (boolean) model.getValueAt(i, 2);

                boolean inserted = absenceDAO.addAbsence(studentId, classe, matiere, dateSQL, heure, absent);
                if (!inserted) success = false;
            }

        } catch (Exception ex) {
            ex.printStackTrace();
            success = false;
        }

        if (success)
            JOptionPane.showMessageDialog(view, "Absences enregistrées dans la base !");
        else
            JOptionPane.showMessageDialog(view, "Erreur lors de l'enregistrement !");
    }

    // MAIN pour lancer l'application
    public static void main(String[] args) {
        AbsenceView view = new AbsenceView();
        new AbsenceController(view);
    }
}

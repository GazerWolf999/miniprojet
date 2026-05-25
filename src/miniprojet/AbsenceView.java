package miniprojet;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class AbsenceView extends JFrame {

    public JComboBox<String> comboClasse;
    public JComboBox<String> comboMatiere;
    public JFormattedTextField txtDate;
    public JFormattedTextField txtHeure;
    public JTable table;
    public JButton btnEnregistrer;

    public AbsenceView() {

        setTitle("Gestion des Absences");
        setSize(750, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLayout(new BorderLayout());

        // 🔵 Titre bleu foncé comme gestionetudiant
        JLabel title = new JLabel("Gestion des Absences", SwingConstants.CENTER);
        title.setOpaque(true);
        title.setBackground(new Color(25, 55, 155));
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 22));
        add(title, BorderLayout.NORTH);

        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));
        add(card, BorderLayout.CENTER);

        comboClasse = new JComboBox<>();
        styleInput(comboClasse);

        comboMatiere = new JComboBox<>();
        styleInput(comboMatiere);

        txtDate = new JFormattedTextField("12/10/2025");
        styleInput(txtDate);

        txtHeure = new JFormattedTextField("10:00");
        styleInput(txtHeure);

        card.add(formRow("Classe :", comboClasse));
        card.add(formRow("Matière :", comboMatiere));
        card.add(formRow("Date :", txtDate));
        card.add(formRow("Heure :", txtHeure));
        card.add(Box.createVerticalStrut(20));

        // Tableau
        String[] colonnes = {"Étudiant", "Absent"};
        DefaultTableModel model = new DefaultTableModel(new Object[][]{}, colonnes) {
            @Override
            public Class<?> getColumnClass(int columnIndex) {
                return (columnIndex == 1) ? Boolean.class : String.class;
            }
        };
        table = new JTable(model);
        table.setRowHeight(30);
        table.setFont(new Font("Arial", Font.PLAIN, 14));

        // 🔵 Header bleu foncé comme gestionetudiant
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 16));
        table.getTableHeader().setBackground(new Color(20, 60, 160));
        table.getTableHeader().setForeground(Color.WHITE);

        card.add(new JScrollPane(table));
        card.add(Box.createVerticalStrut(20));

        // 🔵 Bouton bleu clair comme gestionetudiant
        btnEnregistrer = new JButton("Enregistrer les absences");
        btnEnregistrer.setBackground(new Color(70, 120, 240));
        btnEnregistrer.setForeground(Color.WHITE);
        btnEnregistrer.setFont(new Font("Arial", Font.BOLD, 15));
        btnEnregistrer.setPreferredSize(new Dimension(300, 40));
        btnEnregistrer.setFocusPainted(false);
        btnEnregistrer.setAlignmentX(Component.CENTER_ALIGNMENT);
        card.add(btnEnregistrer);

        setVisible(true);
    }

    private void styleInput(JComponent c) {
        c.setPreferredSize(new Dimension(250, 32));
        c.setFont(new Font("Arial", Font.PLAIN, 14));
    }

    private JPanel formRow(String labelText, JComponent input) {
        JPanel row = new JPanel(new FlowLayout(FlowLayout.LEFT));
        row.setBackground(Color.WHITE);
        JLabel label = new JLabel(labelText);
        label.setPreferredSize(new Dimension(120, 25));
        label.setFont(new Font("Arial", Font.PLAIN, 14));
        row.add(label);
        row.add(input);
        return row;
    }
}

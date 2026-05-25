package miniprojet;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;

public class MatiereView extends JFrame {

    public JTextField txtId, txtNom, txtCoeff, txtHeures, txtAbsences;
    public JComboBox<String> comboSpecialite, comboFiltre, comboEnseignant;
    public JButton btnAjouter, btnModifier, btnSupprimer, btnRechercher;
    public JTable table;
    public DefaultTableModel model;

    Color blue = new Color(59, 130, 246);
    Color darkBlue = new Color(37, 99, 235);

    public MatiereView() {

        setTitle("Application de Gestion des Matières");
        setSize(1150, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(Color.WHITE);
        add(panel);

        Font labelFont = new Font("Arial", Font.BOLD, 16);

        JLabel title = new JLabel("Ajouter une Matière");
        title.setBounds(420, 10, 400, 40);
        title.setFont(new Font("Arial", Font.BOLD, 28));
        title.setForeground(darkBlue);
        panel.add(title);

        JLabel lblId = new JLabel("ID Matière :");
        lblId.setBounds(40, 80, 150, 25);
        lblId.setFont(labelFont);
        panel.add(lblId);

        txtId = createTextField(180, 80);
        panel.add(txtId);

        JLabel lblNom = new JLabel("Nom de la Matière :");
        lblNom.setBounds(400, 80, 180, 25);
        lblNom.setFont(labelFont);
        panel.add(lblNom);

        txtNom = createTextField(580, 80);
        panel.add(txtNom);

        JLabel lblSpec = new JLabel("Spécialité :");
        lblSpec.setBounds(40, 130, 150, 25);
        lblSpec.setFont(labelFont);
        panel.add(lblSpec);

        comboSpecialite = new JComboBox<>(new String[]{"Informatique", "Business", "Design"});
        comboSpecialite.setBounds(180, 130, 200, 30);
        comboSpecialite.setFont(new Font("Arial", Font.PLAIN, 14));
        panel.add(comboSpecialite);

        JLabel lblCoeff = new JLabel("Coefficient :");
        lblCoeff.setBounds(400, 130, 150, 25);
        lblCoeff.setFont(labelFont);
        panel.add(lblCoeff);

        txtCoeff = createTextField(580, 130);
        panel.add(txtCoeff);

        JLabel lblHeures = new JLabel("Nombre d'heures par semaine :");
        lblHeures.setBounds(40, 180, 280, 25);
        lblHeures.setFont(labelFont);
        panel.add(lblHeures);

        txtHeures = createTextField(300, 180);
        panel.add(txtHeures);

        JLabel lblAbs = new JLabel("Nombre d'absences autorisées :");
        lblAbs.setBounds(400, 180, 280, 25);
        lblAbs.setFont(labelFont);
        panel.add(lblAbs);

        txtAbsences = createTextField(640, 180);
        panel.add(txtAbsences);

        JLabel lblEns = new JLabel("Enseignant Responsable :");
        lblEns.setBounds(40, 230, 250, 25);
        lblEns.setFont(labelFont);
        panel.add(lblEns);

        // ⚠️ NOUVEAU : Liste déroulante Enseignants
        comboEnseignant = new JComboBox<>(new String[]{
                "Ahmed Ben Salah",
                "Sara Amri",
                "Youssef Kacem",
                "Ines Gharbi"
        });
        comboEnseignant.setBounds(260, 230, 200, 30);
        comboEnseignant.setFont(new Font("Arial", Font.PLAIN, 14));
        panel.add(comboEnseignant);

        btnAjouter = createButton("➕ Ajouter");
        btnAjouter.setBounds(40, 290, 180, 45);
        panel.add(btnAjouter);

        btnModifier = createButton("✏️ Modifier");
        btnModifier.setBounds(240, 290, 180, 45);
        panel.add(btnModifier);

        btnSupprimer = createButton("❌ Supprimer");
        btnSupprimer.setBounds(440, 290, 180, 45);
        panel.add(btnSupprimer);

        btnRechercher = createButton("🔍 Rechercher");
        btnRechercher.setBounds(640, 290, 180, 45);
        panel.add(btnRechercher);

        JLabel lblFiltre = new JLabel("Filtrer par spécialité :");
        lblFiltre.setBounds(850, 295, 200, 30);
        lblFiltre.setFont(labelFont);
        panel.add(lblFiltre);

        comboFiltre = new JComboBox<>(new String[]{"Toutes", "Informatique", "Business", "Design"});
        comboFiltre.setBounds(1030, 295, 100, 30);
        panel.add(comboFiltre);

        String[] columns = {"ID", "Nom", "Spécialité", "Coefficient", "Heures / Semaine",
                "Absences Autorisées", "Enseignant"};
        model = new DefaultTableModel(columns, 0);

        table = new JTable(model);
        table.setRowHeight(30);
        table.setFont(new Font("Arial", Font.PLAIN, 14));

        JTableHeader header = table.getTableHeader();
        header.setBackground(blue);
        header.setForeground(Color.WHITE);
        header.setFont(new Font("Arial", Font.BOLD, 16));

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBounds(40, 350, 1090, 250);
        panel.add(scroll);

        setVisible(true);
    }

    private JTextField createTextField(int x, int y) {
        JTextField txt = new JTextField();
        txt.setBounds(x, y, 200, 30);
        txt.setFont(new Font("Arial", Font.PLAIN, 14));
        txt.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1));
        return txt;
    }

    private JButton createButton(String text) {
        JButton btn = new JButton(text);
        btn.setBackground(blue);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Arial", Font.BOLD, 16));
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder());
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return btn;
    }
}

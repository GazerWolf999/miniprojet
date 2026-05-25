package miniprojet;

import javax.swing.*;
import java.awt.*;

public class gestionetudiant extends JFrame {
    public JButton btnAjouter, btnModifier, btnSupprimer, btnRechercher;
    public JTextField txtId, txtNom, txtPrenom, txtClasse;
    public JTable table;

    public gestionetudiant() {
        setTitle("Gestion des Étudiants");
        setSize(1100, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JLabel title = new JLabel("Gestion des Étudiants", SwingConstants.CENTER);
        title.setOpaque(true);
        title.setBackground(new Color(25, 55, 155));
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 24));
        add(title, BorderLayout.NORTH);

        JPanel main = new JPanel(new BorderLayout());
        main.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        add(main);

        JPanel form = new JPanel(new GridLayout(2, 4, 10, 10));
        txtId = new JTextField();
        txtNom = new JTextField();
        txtPrenom = new JTextField();
        txtClasse = new JTextField();

        form.add(new JLabel("ID :")); form.add(new JLabel("Nom :"));
        form.add(new JLabel("Prénom :")); form.add(new JLabel("Classe :"));

        form.add(txtId); form.add(txtNom); form.add(txtPrenom); form.add(txtClasse);

        main.add(form, BorderLayout.NORTH);

        JPanel bottomPanel = new JPanel();
        bottomPanel.setLayout(new BoxLayout(bottomPanel, BoxLayout.Y_AXIS));

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        btnAjouter = new JButton("➕ Ajouter");
        btnModifier = new JButton("✏️ Modifier");
        btnSupprimer = new JButton("❌ Supprimer");
        btnRechercher = new JButton("🔍 Rechercher");

        JButton[] buttons = { btnAjouter, btnModifier, btnSupprimer, btnRechercher };
        for (JButton b : buttons) {
            b.setPreferredSize(new Dimension(150, 40));
            b.setBackground(new Color(70, 120, 240));
            b.setForeground(Color.WHITE);
            b.setFont(new Font("Arial", Font.BOLD, 14));
            b.setFocusable(false);
        }

        for (JButton b : buttons) btnPanel.add(b);

        table = new JTable();
        table.setRowHeight(30);
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 16));
        table.getTableHeader().setBackground(new Color(20, 60, 160));
        table.getTableHeader().setForeground(Color.WHITE);

        JScrollPane scroll = new JScrollPane(table);

        bottomPanel.add(btnPanel);
        bottomPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        bottomPanel.add(scroll);

        main.add(bottomPanel, BorderLayout.CENTER);
    }

    public static void main(String[] args) {
        gestionetudiant view = new gestionetudiant();
        new controller.StudentController(view);
        view.setVisible(true);
    }
}

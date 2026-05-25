package miniprojet;

import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

public class JustificationView extends JFrame {

    /* ===== FORM ===== */
    public JTextField txtNom;
    public JTextField txtPrenom;
    public JTextArea txtMotif;
    public JFormattedTextField txtDate; // nouveau champ
    public JButton btnFile;
    public JButton btnAdd;
    public JLabel lblFile;

    private File selectedFile;

    public JustificationView() {
        setTitle("Justification d'Absence");
        setSize(500, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        initUI();
    }

    private void initUI() {
        JPanel main = new JPanel(new BorderLayout(10, 10));
        main.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel title = new JLabel("Justification d'Absence", JLabel.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));
        main.add(title, BorderLayout.NORTH);

        JPanel form = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Nom
        gbc.gridx = 0; gbc.gridy = 0;
        form.add(new JLabel("Nom :"), gbc);
        gbc.gridx = 1;
        txtNom = new JTextField();
        form.add(txtNom, gbc);

        // Prénom
        gbc.gridx = 0; gbc.gridy++;
        form.add(new JLabel("Prénom :"), gbc);
        gbc.gridx = 1;
        txtPrenom = new JTextField();
        form.add(txtPrenom, gbc);

        // Motif
        gbc.gridx = 0; gbc.gridy++;
        form.add(new JLabel("Motif :"), gbc);
        gbc.gridx = 1;
        txtMotif = new JTextArea(3, 20);
        txtMotif.setLineWrap(true);
        txtMotif.setWrapStyleWord(true);
        form.add(new JScrollPane(txtMotif), gbc);

        // Date
        gbc.gridx = 0; gbc.gridy++;
        form.add(new JLabel("Date :"), gbc);
        gbc.gridx = 1;
        txtDate = new JFormattedTextField(new SimpleDateFormat("dd/MM/yyyy"));
        txtDate.setValue(new Date()); // valeur par défaut = aujourd'hui
        form.add(txtDate, gbc);

        // Fichier
        gbc.gridx = 0; gbc.gridy++;
        form.add(new JLabel("Certificat :"), gbc);
        gbc.gridx = 1;
        btnFile = new JButton("Choisir fichier");
        form.add(btnFile, gbc);

        gbc.gridy++;
        lblFile = new JLabel("Aucun fichier sélectionné");
        lblFile.setForeground(Color.GRAY);
        form.add(lblFile, gbc);

        // Bouton Envoyer
        gbc.gridy++;
        btnAdd = new JButton("Envoyer");
        btnAdd.setBackground(new Color(0, 120, 255));
        btnAdd.setForeground(Color.WHITE);
        btnAdd.setFocusPainted(false);
        form.add(btnAdd, gbc);

        main.add(form, BorderLayout.CENTER);
        add(main);

        // Actions
        btnFile.addActionListener(e -> {
            JFileChooser fc = new JFileChooser();
            if (fc.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
                setSelectedFile(fc.getSelectedFile());
            }
        });

        btnAdd.addActionListener(e -> {
            txtNom.setText("");
            txtPrenom.setText("");
            txtMotif.setText("");
            txtDate.setValue(new Date());
            setSelectedFile(null);
        });
    }

    public File getSelectedFile() {
        return selectedFile;
    }

    public void setSelectedFile(File f) {
        selectedFile = f;
        lblFile.setText(f != null ? f.getName() : "Aucun fichier sélectionné");
    }

    
}

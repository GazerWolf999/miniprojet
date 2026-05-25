package miniprojet;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class validation extends JFrame {

    public JTable table;
    public DefaultTableModel tableModel;
    public JButton btnValider, btnRejeter;

    public validation() {
        setTitle("Validation des Justifications");
        setSize(800, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel title = new JLabel("Gestion des Justifications", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 22));

  
        tableModel = new DefaultTableModel(
                new Object[]{"Nom","Prenom", "Motif", "Certificat", "Date"}, 0
        );

        table = new JTable(tableModel);
        JScrollPane scroll = new JScrollPane(table);

       

        btnValider = new JButton("Valider");
        btnValider.setBackground(new Color(76, 175, 80));
        btnValider.setForeground(Color.WHITE);

        btnRejeter = new JButton("Rejeter");
        btnRejeter.setBackground(new Color(220, 53, 69));
        btnRejeter.setForeground(Color.WHITE);

        JPanel panelButtons = new JPanel();
        panelButtons.add(btnValider);
        panelButtons.add(btnRejeter);

        add(title, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);
        add(panelButtons, BorderLayout.SOUTH);
    }
    public void setValidationAction(java.awt.event.ActionListener listener) {
        btnValider.addActionListener(listener);
    }


   
}

package com.ardp.ems;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class DisplayAllEmployees extends JFrame {
    private static final long serialVersionUID = 1L;

    String url = "jdbc:mysql://localhost:3306/EMS";
    String user = "root";
    String password = "root";

    public DisplayAllEmployees() {
        // Modern Look and Feel
        try {
            UIManager.setLookAndFeel("com.formdev.flatlaf.FlatLightLaf"); // Requires FlatLaf dependency
        } catch (Exception e) {
            System.out.println("Failed to load FlatLaf theme");
        }

        setTitle("👩‍💻 Employee Management - All Employees");
        setSize(850, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        getContentPane().setLayout(new BorderLayout(15, 15));
        getContentPane().setBackground(new Color(245, 247, 250));

        // Header Label
        JLabel header = new JLabel("All Employees", SwingConstants.CENTER);
        header.setFont(new Font("Segoe UI", Font.BOLD, 28));
        header.setForeground(new Color(40, 40, 40));
        header.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        getContentPane().add(header, BorderLayout.NORTH);

        // Table Model
        String[] columns = {"ID", "Name", "Salary", "Department", "Position"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);
        JTable table = new JTable(model);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        table.setRowHeight(28);

        // Header Styling
        JTableHeaderStyler(table);

        // Alternating Row Colors
        table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                                                           boolean isSelected, boolean hasFocus,
                                                           int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                if (!isSelected) {
                    c.setBackground(row % 2 == 0 ? new Color(230, 247, 255) : Color.WHITE);
                } else {
                    c.setBackground(new Color(102, 178, 255));
                    c.setForeground(Color.BLACK);
                }
                return c;
            }
        });

        // Fetch Data from DB
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            try (Connection con = DriverManager.getConnection(url, user, password);
                 Statement st = con.createStatement();
                 ResultSet rs = st.executeQuery("SELECT * FROM Employees")) {
                while (rs.next()) {
                    Object[] row = {rs.getInt(1), rs.getString(2), rs.getDouble(3), rs.getString(4), rs.getString(5)};
                    model.addRow(row);
                }
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage(),
                    "Database Error", JOptionPane.ERROR_MESSAGE);
        }

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        getContentPane().add(scrollPane, BorderLayout.CENTER);

        // Back Button
        JButton back = new JButton("Back");
        back.setFont(new Font("Segoe UI", Font.BOLD, 18));
        back.setForeground(Color.WHITE);
        back.setBackground(new Color(51, 102, 255));
        back.setFocusPainted(false);
        back.setBorder(BorderFactory.createEmptyBorder(10, 25, 10, 25));

        // Hover effect
        back.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                back.setBackground(new Color(30, 80, 200));
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                back.setBackground(new Color(51, 102, 255));
            }
        });

        back.addActionListener(e -> {
            new Home().setVisible(true);
            this.dispose();
        });

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottomPanel.setBackground(new Color(245, 247, 250));
        bottomPanel.add(back);
        getContentPane().add(bottomPanel, BorderLayout.SOUTH);
    }

    // Custom Header Style
    private void JTableHeaderStyler(JTable table) {
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 16));
        table.getTableHeader().setBackground(new Color(51, 102, 255));
        table.getTableHeader().setForeground(Color.WHITE);
        table.getTableHeader().setPreferredSize(new Dimension(100, 35));
    }

    // Main method for testing
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new DisplayAllEmployees().setVisible(true));
    }
}

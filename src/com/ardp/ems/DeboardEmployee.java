package com.ardp.ems;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.sql.*;

public class DeboardEmployee extends JFrame {
    private static final long serialVersionUID = 1L;

    JTextField idField;
    JTable table;
    DefaultTableModel tableModel;

    String url = "jdbc:mysql://localhost:3306/EMS";
    String user = "root";
    String password = "root";

    public DeboardEmployee() {
        setTitle("Deboard Employee");
        setSize(800, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // 🌟 Top panel with header
        JPanel topPanel = new JPanel(new GridBagLayout());
        topPanel.setBackground(new Color(245, 247, 250));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);

        JLabel header = new JLabel("Deboard Employee");
        header.setFont(new Font("SansSerif", Font.BOLD, 22));
        header.setHorizontalAlignment(SwingConstants.CENTER);
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 4;
        topPanel.add(header, gbc);

        gbc.gridwidth = 1;
        gbc.gridy = 1;

        JLabel idLabel = new JLabel("Employee ID:");
        idLabel.setFont(new Font("SansSerif", Font.PLAIN, 16));
        gbc.gridx = 0;
        topPanel.add(idLabel, gbc);

        idField = new JTextField(10);
        idField.setFont(new Font("SansSerif", Font.PLAIN, 15));
        gbc.gridx = 1;
        topPanel.add(idField, gbc);

        JButton submit = new JButton("Search");
        styleButton(submit, new Color(230, 126, 34));
        gbc.gridx = 2;
        topPanel.add(submit, gbc);

        JButton deboard = new JButton("Confirm Deboard");
        styleButton(deboard, new Color(46, 204, 113));
        gbc.gridx = 3;
        topPanel.add(deboard, gbc);

        JButton back = new JButton("Back");
        styleButton(back, new Color(52, 152, 219));
        gbc.gridx = 4;
        topPanel.add(back, gbc);

        add(topPanel, BorderLayout.NORTH);

        // 🌟 Table section
        tableModel = new DefaultTableModel();
        tableModel.setColumnIdentifiers(new String[]{"ID", "Name", "Salary", "Department", "Position"});

        table = new JTable(tableModel);
        table.setFont(new Font("SansSerif", Font.PLAIN, 14));
        table.setRowHeight(28);
        table.setSelectionBackground(new Color(200, 230, 255));

        JTableHeader tableHeader = table.getTableHeader();
        tableHeader.setFont(new Font("SansSerif", Font.BOLD, 15));
        tableHeader.setBackground(new Color(240, 240, 240));

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.getViewport().setBackground(Color.WHITE);
        add(scrollPane, BorderLayout.CENTER);

        // 🌟 Actions
        submit.addActionListener(e -> displayEmployee());
        deboard.addActionListener(e -> deboardEmployee());
        back.addActionListener(e -> {
            new Home().setVisible(true);
            this.dispose();
        });
    }

    // Helper to style buttons
    private void styleButton(JButton button, Color bgColor) {
        button.setBackground(bgColor);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("SansSerif", Font.BOLD, 14));
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(8, 15, 8, 15));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    void displayEmployee() {
        tableModel.setRowCount(0); // Clear previous data
        try {
            int empId = Integer.parseInt(idField.getText().trim());
            Class.forName("com.mysql.cj.jdbc.Driver");
            try (Connection con = DriverManager.getConnection(url, user, password);
                 PreparedStatement ps = con.prepareStatement("SELECT * FROM Employees WHERE emp_id = ?")) {
                ps.setInt(1, empId);
                ResultSet rs = ps.executeQuery();
                if (rs.next()) {
                    Object[] row = {
                            rs.getInt("emp_id"),
                            rs.getString("emp_name"),
                            rs.getDouble("emp_salary"),
                            rs.getString("emp_department"),
                            rs.getString("emp_position")
                    };
                    tableModel.addRow(row);
                } else {
                    JOptionPane.showMessageDialog(this, "❌ Employee not found");
                }
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Enter a valid Employee ID");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    void deboardEmployee() {
        try {
            int empId = Integer.parseInt(idField.getText().trim());
            Class.forName("com.mysql.cj.jdbc.Driver");
            try (Connection con = DriverManager.getConnection(url, user, password);
                 PreparedStatement ps = con.prepareStatement("DELETE FROM Employees WHERE emp_id=?")) {
                ps.setInt(1, empId);
                int res = ps.executeUpdate();
                if (res > 0) {
                    JOptionPane.showMessageDialog(this, "✅ Employee Deboarded Successfully");
                    tableModel.setRowCount(0); // Clear table
                    idField.setText("");
                } else {
                    JOptionPane.showMessageDialog(this, "❌ Employee not found or already removed");
                }
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Enter a valid Employee ID");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new DeboardEmployee().setVisible(true));
    }
}

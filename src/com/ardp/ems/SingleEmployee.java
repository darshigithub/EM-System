package com.ardp.ems;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class SingleEmployee extends JFrame {
    private static final long serialVersionUID = 1L;

    JTextField idField;
    JTable table;
    DefaultTableModel tableModel;

    String url = "jdbc:mysql://localhost:3306/EMS";
    String user = "root";
    String password = "root";

    public SingleEmployee() {
        // Modern Look & Feel
        try {
            UIManager.setLookAndFeel("com.formdev.flatlaf.FlatLightLaf"); // Requires FlatLaf jar
        } catch (Exception e) {
            System.out.println("FlatLaf theme failed, using default.");
        }

        setTitle("🔎 Employee Details");
        setSize(800, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setLayout(new BorderLayout(15, 15));
        getContentPane().setBackground(new Color(245, 247, 250));

        // Header Label
        JLabel header = new JLabel("Search Employee by ID", SwingConstants.CENTER);
        header.setFont(new Font("Segoe UI", Font.BOLD, 26));
        header.setForeground(new Color(40, 40, 40));
        header.setBorder(BorderFactory.createEmptyBorder(15, 0, 10, 0));
        getContentPane().add(header, BorderLayout.NORTH);

        // Top Panel (Input)
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 15));
        topPanel.setBackground(new Color(245, 247, 250));

        JLabel label = new JLabel("Employee ID:");
        label.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        topPanel.add(label);

        idField = new JTextField(12);
        idField.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        idField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(180, 180, 180), 1, true),
                BorderFactory.createEmptyBorder(5, 8, 5, 8)
        ));
        topPanel.add(idField);

        JButton submit = createStyledButton("Search");
        JButton back = createStyledButton("Back");

        topPanel.add(submit);
        topPanel.add(back);

        getContentPane().add(topPanel, BorderLayout.PAGE_START);

        // Table
        tableModel = new DefaultTableModel(new String[]{"ID", "Name", "Salary", "Department", "Position"}, 0);
        table = new JTable(tableModel);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        table.setRowHeight(28);

        // Table Header Styling
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 16));
        table.getTableHeader().setBackground(new Color(51, 102, 255));
        table.getTableHeader().setForeground(Color.WHITE);
        table.getTableHeader().setPreferredSize(new Dimension(100, 35));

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

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        getContentPane().add(scrollPane, BorderLayout.CENTER);

        // Button Actions
        submit.addActionListener(e -> fetchEmployee());
        back.addActionListener(e -> {
            new Home().setVisible(true);
            this.dispose();
        });
    }

    // Method to create modern styled button
    private JButton createStyledButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 16));
        button.setForeground(Color.WHITE);
        button.setBackground(new Color(51, 102, 255));
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(8, 20, 8, 20));

        // Hover effect
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(new Color(30, 80, 200));
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(new Color(51, 102, 255));
            }
        });
        return button;
    }

    // Fetch employee details
    void fetchEmployee() {
        tableModel.setRowCount(0);
        try {
            int empId = Integer.parseInt(idField.getText());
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
                    JOptionPane.showMessageDialog(this, "⚠ Employee not found", "Not Found", JOptionPane.WARNING_MESSAGE);
                }
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "⚠ Enter a valid Employee ID", "Input Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "❌ Error: " + e.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }

    // For testing
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new SingleEmployee().setVisible(true));
    }
}

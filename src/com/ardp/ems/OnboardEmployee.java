package com.ardp.ems;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class OnboardEmployee extends JFrame {
    private static final long serialVersionUID = 1L;

    JTextField nameField, salaryField, deptField, posField;
    String url = "jdbc:mysql://localhost:3306/EMS";
    String user = "root";
    String password = "root";

    public OnboardEmployee() {
        setTitle("Employee Onboarding");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 450);
        setLocationRelativeTo(null); // Center screen

        // 🌟 Modern background
        getContentPane().setBackground(new Color(245, 247, 250));
        getContentPane().setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10); // spacing

        Font labelFont = new Font("SansSerif", Font.PLAIN, 16);
        Font fieldFont = new Font("SansSerif", Font.PLAIN, 15);

        JLabel header = new JLabel("Onboard New Employee");
        header.setFont(new Font("SansSerif", Font.BOLD, 22));
        header.setHorizontalAlignment(SwingConstants.CENTER);
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        getContentPane().add(header, gbc);
        gbc.gridwidth = 1; // reset

        // Name
        gbc.gridx = 0; gbc.gridy = 1;
        getContentPane().add(new JLabel("Name:", SwingConstants.RIGHT), gbc);
        nameField = new JTextField(20);
        nameField.setFont(fieldFont);
        gbc.gridx = 1;
        getContentPane().add(nameField, gbc);

        // Salary
        gbc.gridx = 0; gbc.gridy = 2;
        getContentPane().add(new JLabel("Salary:", SwingConstants.RIGHT), gbc);
        salaryField = new JTextField(20);
        salaryField.setFont(fieldFont);
        gbc.gridx = 1;
        getContentPane().add(salaryField, gbc);

        // Department
        gbc.gridx = 0; gbc.gridy = 3;
        getContentPane().add(new JLabel("Department:", SwingConstants.RIGHT), gbc);
        deptField = new JTextField(20);
        deptField.setFont(fieldFont);
        gbc.gridx = 1;
        getContentPane().add(deptField, gbc);

        // Position
        gbc.gridx = 0; gbc.gridy = 4;
        getContentPane().add(new JLabel("Position:", SwingConstants.RIGHT), gbc);
        posField = new JTextField(20);
        posField.setFont(fieldFont);
        gbc.gridx = 1;
        getContentPane().add(posField, gbc);

        // Buttons Panel
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(new Color(245, 247, 250));

        JButton onboardBtn = new JButton("Onboard");
        onboardBtn.setBackground(new Color(46, 204, 113));
        onboardBtn.setForeground(Color.WHITE);
        onboardBtn.setFont(new Font("SansSerif", Font.BOLD, 15));
        onboardBtn.setFocusPainted(false);

        JButton backBtn = new JButton("Back");
        backBtn.setBackground(new Color(52, 152, 219));
        backBtn.setForeground(Color.WHITE);
        backBtn.setFont(new Font("SansSerif", Font.BOLD, 15));
        backBtn.setFocusPainted(false);

        buttonPanel.add(onboardBtn);
        buttonPanel.add(backBtn);

        gbc.gridx = 0; gbc.gridy = 5; gbc.gridwidth = 2;
        getContentPane().add(buttonPanel, gbc);

        // Actions
        onboardBtn.addActionListener(e -> onboardEmployee());
        backBtn.addActionListener(e -> { new Home().setVisible(true); this.dispose(); });
    }

    void onboardEmployee() {
        String name = nameField.getText().trim();
        String salaryText = salaryField.getText().trim();
        String dept = deptField.getText().trim();
        String pos = posField.getText().trim();

        if (name.isEmpty() || salaryText.isEmpty() || dept.isEmpty() || pos.isEmpty()) {
            JOptionPane.showMessageDialog(this, "All fields are required!");
            return;
        }

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            try (Connection con = DriverManager.getConnection(url, user, password);
                 PreparedStatement ps = con.prepareStatement(
                     "INSERT INTO Employees(emp_name, emp_salary, emp_department, emp_position) VALUES (?,?,?,?)")) {

                ps.setString(1, name);
                ps.setDouble(2, Double.parseDouble(salaryText));
                ps.setString(3, dept);
                ps.setString(4, pos);

                int res = ps.executeUpdate();
                if (res > 0) {
                    JOptionPane.showMessageDialog(this, "✅ Employee Onboarded Successfully!");
                    nameField.setText("");
                    salaryField.setText("");
                    deptField.setText("");
                    posField.setText("");
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "❌ Error: " + e.getMessage());
        }
    }
}

package com.ardp.ems;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class UpdateEmployee extends JFrame {
	private static final long serialVersionUID = 1L;

	JTextField idField, nameField, salaryField, deptField, posField;
	String url = "jdbc:mysql://localhost:3306/EMS";
	String user = "root";
	String password = "root";

	public UpdateEmployee() {
		setTitle("Update Employee");
		setSize(650, 500);
		setLocationRelativeTo(null);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

		// 🌟 Background & layout
		getContentPane().setBackground(new Color(245, 247, 250));
		getContentPane().setLayout(new GridBagLayout());
		GridBagConstraints gbc = new GridBagConstraints();
		gbc.insets = new Insets(10, 10, 10, 10);
		gbc.anchor = GridBagConstraints.WEST;

		Font labelFont = new Font("SansSerif", Font.PLAIN, 16);
		Font fieldFont = new Font("SansSerif", Font.PLAIN, 15);

		// Header
		JLabel header = new JLabel("Update Employee Details");
		header.setFont(new Font("SansSerif", Font.BOLD, 22));
		header.setHorizontalAlignment(SwingConstants.CENTER);
		gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
		getContentPane().add(header, gbc);
		gbc.gridwidth = 1;

		// Employee ID
		gbc.gridx = 0; gbc.gridy = 1;
		JLabel idLabel = new JLabel("Employee ID:");
		idLabel.setFont(labelFont);
		getContentPane().add(idLabel, gbc);

		gbc.gridx = 1;
		idField = new JTextField(20);
		idField.setFont(fieldFont);
		getContentPane().add(idField, gbc);

		// Name
		gbc.gridx = 0; gbc.gridy = 2;
		JLabel nameLabel = new JLabel("Name:");
		nameLabel.setFont(labelFont);
		getContentPane().add(nameLabel, gbc);

		gbc.gridx = 1;
		nameField = new JTextField(20);
		nameField.setFont(fieldFont);
		nameField.setEditable(false);
		getContentPane().add(nameField, gbc);

		// Salary
		gbc.gridx = 0; gbc.gridy = 3;
		JLabel salaryLabel = new JLabel("Salary:");
		salaryLabel.setFont(labelFont);
		getContentPane().add(salaryLabel, gbc);

		gbc.gridx = 1;
		salaryField = new JTextField(20);
		salaryField.setFont(fieldFont);
		salaryField.setEditable(false);
		getContentPane().add(salaryField, gbc);

		// Department
		gbc.gridx = 0; gbc.gridy = 4;
		JLabel deptLabel = new JLabel("Department:");
		deptLabel.setFont(labelFont);
		getContentPane().add(deptLabel, gbc);

		gbc.gridx = 1;
		deptField = new JTextField(20);
		deptField.setFont(fieldFont);
		deptField.setEditable(false);
		getContentPane().add(deptField, gbc);

		// Position
		gbc.gridx = 0; gbc.gridy = 5;
		JLabel posLabel = new JLabel("Position:");
		posLabel.setFont(labelFont);
		getContentPane().add(posLabel, gbc);

		gbc.gridx = 1;
		posField = new JTextField(20);
		posField.setFont(fieldFont);
		posField.setEditable(false);
		getContentPane().add(posField, gbc);

		// Buttons
		JPanel buttonPanel = new JPanel();
		buttonPanel.setBackground(new Color(245, 247, 250));

		JButton fetchBtn = new JButton("Fetch");
		fetchBtn.setBackground(new Color(230, 126, 34));
		fetchBtn.setForeground(Color.WHITE);
		fetchBtn.setFont(new Font("SansSerif", Font.BOLD, 15));
		fetchBtn.setFocusPainted(false);

		JButton updateBtn = new JButton("Update");
		updateBtn.setBackground(new Color(46, 204, 113));
		updateBtn.setForeground(Color.WHITE);
		updateBtn.setFont(new Font("SansSerif", Font.BOLD, 15));
		updateBtn.setFocusPainted(false);

		JButton backBtn = new JButton("Back");
		backBtn.setBackground(new Color(52, 152, 219));
		backBtn.setForeground(Color.WHITE);
		backBtn.setFont(new Font("SansSerif", Font.BOLD, 15));
		backBtn.setFocusPainted(false);

		buttonPanel.add(fetchBtn);
		buttonPanel.add(updateBtn);
		buttonPanel.add(backBtn);

		gbc.gridx = 0; gbc.gridy = 6; gbc.gridwidth = 2;
		getContentPane().add(buttonPanel, gbc);

		// Actions
		fetchBtn.addActionListener(e -> fetchEmployee());
		updateBtn.addActionListener(e -> updateEmployee());
		backBtn.addActionListener(e -> { new Home().setVisible(true); this.dispose(); });
	}

	private void fetchEmployee() {
		try {
			int empId = Integer.parseInt(idField.getText().trim());
			Class.forName("com.mysql.cj.jdbc.Driver");
			try (Connection con = DriverManager.getConnection(url, user, password);
					PreparedStatement ps = con.prepareStatement("SELECT * FROM Employees WHERE emp_id = ?")) {

				ps.setInt(1, empId);
				ResultSet rs = ps.executeQuery();
				if (rs.next()) {
					idField.setText(String.valueOf(rs.getInt("emp_id")));
					idField.setEditable(false);

					nameField.setText(rs.getString("emp_name"));
					salaryField.setText(String.valueOf(rs.getDouble("emp_salary")));
					deptField.setText(rs.getString("emp_department"));
					posField.setText(rs.getString("emp_position"));

					// Enable editing
					nameField.setEditable(true);
					salaryField.setEditable(true);
					deptField.setEditable(true);
					posField.setEditable(true);
				} else {
					JOptionPane.showMessageDialog(this, "Employee not found!");
					clearFields();
				}
			}
		} catch (NumberFormatException e) {
			JOptionPane.showMessageDialog(this, "Enter a valid Employee ID");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void updateEmployee() {
		try {
			int empId = Integer.parseInt(idField.getText().trim());
			String name = nameField.getText().trim();
			String dept = deptField.getText().trim();
			String pos = posField.getText().trim();
			double salary = Double.parseDouble(salaryField.getText().trim());

			if (name.isEmpty() || dept.isEmpty() || pos.isEmpty()) {
				JOptionPane.showMessageDialog(this, "All fields are required!");
				return;
			}

			Class.forName("com.mysql.cj.jdbc.Driver");
			try (Connection con = DriverManager.getConnection(url, user, password);
					PreparedStatement ps = con.prepareStatement(
							"UPDATE Employees SET emp_name=?, emp_salary=?, emp_department=?, emp_position=? WHERE emp_id=?")) {

				ps.setString(1, name);
				ps.setDouble(2, salary);
				ps.setString(3, dept);
				ps.setString(4, pos);
				ps.setInt(5, empId);

				int res = ps.executeUpdate();
				if (res > 0) {
					JOptionPane.showMessageDialog(this, "✅ Employee updated successfully!");
					clearFields();
				} else {
					JOptionPane.showMessageDialog(this, "❌ Update failed!");
				}
			}
		} catch (NumberFormatException e) {
			JOptionPane.showMessageDialog(this, "Enter valid numbers for Employee ID and Salary");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void clearFields() {
		idField.setText("");
		idField.setEditable(true);
		nameField.setText("");
		salaryField.setText("");
		deptField.setText("");
		posField.setText("");

		nameField.setEditable(false);
		salaryField.setEditable(false);
		deptField.setEditable(false);
		posField.setEditable(false);
	}

	public static void main(String[] args) {
		SwingUtilities.invokeLater(() -> new UpdateEmployee().setVisible(true));
	}
}

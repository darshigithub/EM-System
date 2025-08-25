package com.ardp.ems;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import org.eclipse.wb.swing.FocusTraversalOnArray;
import java.awt.Component;

public class Home extends JFrame {
    private static final long serialVersionUID = 1L;

    public Home() {
    	setBackground(new Color(255, 255, 255));
        getContentPane().setFont(new Font("Tahoma", Font.PLAIN, 20));
        getContentPane().setBackground(new Color(128, 255, 128)); // light modern background
        setTitle("EMS");
        setExtendedState(JFrame.MAXIMIZED_BOTH); // Full screen
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setLayout(null);

        // Modern Heading
        JLabel lblNewLabel = new JLabel("Employee Management System", SwingConstants.CENTER);
        lblNewLabel.setFont(new Font("Segoe UI", Font.BOLD, 50));
        lblNewLabel.setForeground(new Color(0, 100, 0));
        lblNewLabel.setBounds(250, 100, 1000, 80);
        getContentPane().add(lblNewLabel);

        // Buttons
        JButton viewAllBtn = createModernButton("VIEW ALL Employees", 400, 250);
        JButton viewSingleBtn = createModernButton("VIEW Employee", 800, 250);
        JButton addBtn = createModernButton("ADD Employee", 400, 380);
        JButton deboardBtn = createModernButton("Delete Employee", 800, 380);
        JButton updateBtn = createModernButton("Update Employee", 600, 510);

        getContentPane().add(viewAllBtn);
        getContentPane().add(viewSingleBtn);
        getContentPane().add(addBtn);
        getContentPane().add(deboardBtn);
        getContentPane().add(updateBtn);

        getContentPane().setFocusTraversalPolicy(
                new FocusTraversalOnArray(new Component[]{viewAllBtn, viewSingleBtn, addBtn, deboardBtn, updateBtn, lblNewLabel})
        );

        // Button Actions
        viewAllBtn.addActionListener(e -> { new DisplayAllEmployees().setVisible(true); dispose(); });
        viewSingleBtn.addActionListener(e -> { new SingleEmployee().setVisible(true); dispose(); });
        addBtn.addActionListener(e -> { new OnboardEmployee().setVisible(true); dispose(); });
        deboardBtn.addActionListener(e -> { new DeboardEmployee().setVisible(true); dispose(); });
        updateBtn.addActionListener(e -> { new UpdateEmployee().setVisible(true); dispose(); });
    }

    // Method to create modern buttons
    private JButton createModernButton(String text, int x, int y) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 22));
        button.setForeground(Color.WHITE);
        button.setBackground(new Color(51, 102, 255));
        button.setBounds(x, y, 300, 60);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder());
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        // Hover effect
        button.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) { button.setBackground(new Color(30, 80, 200)); }
            public void mouseExited(MouseEvent e) { button.setBackground(new Color(51, 102, 255)); }
        });

        return button;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Home().setVisible(true));
    }
}

package ui;

import model.Student;
import monitor.Monitor;
import report.Report;
import mail.MailService;

import javax.swing.*;
import java.awt.*;
import java.time.LocalTime;

public class DashboardUI extends JFrame {

    Monitor monitor;

    public DashboardUI(Student student) {
        setTitle("Student Dashboard");
        setSize(400, 300);
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);

        JLabel welcome = new JLabel("Welcome, " + student.name);
        welcome.setFont(new Font("Arial", Font.BOLD, 16));
        welcome.setBounds(100, 30, 250, 30);
        add(welcome);

        JButton logoutBtn = new JButton("LOGOUT");
        logoutBtn.setBounds(130, 120, 120, 40);
        add(logoutBtn);

        monitor = new Monitor();
        monitor.startMonitoring();

        logoutBtn.addActionListener(e -> {
            student.logoutTime = LocalTime.now().toString();
            monitor.stopMonitoring();

            Report.generate(student, monitor.getLogs());
            MailService.send();

            JOptionPane.showMessageDialog(this,
                    "Logged out successfully.\nReport sent to HOD.");
            System.exit(0);
        });

        setVisible(true);
    }
}

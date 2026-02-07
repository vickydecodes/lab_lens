package ui;

import model.Student;

import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.time.LocalTime;

public class StudentLogin extends JFrame {

    public JTextField nameField, rollField, emailField;
    public JLabel photoLabel;
    public String photoPath;

    public StudentLoginUI() {
        setTitle("Smart Lab Login");
        setSize(500, 450);
        setLayout(null);
        getContentPane().setBackground(new Color(245, 248, 255));

        JLabel title = new JLabel("STUDENT LAB LOGIN");
        title.setFont(new Font("Arial", Font.BOLD, 20));
        title.setBounds(150, 20, 300, 30);
        add(title);

        addLabel("Name:", 80);
        nameField = addTextField(80);

        addLabel("Roll No:", 130);
        rollField = addTextField(130);

        addLabel("Email:", 180);
        emailField = addTextField(180);

        photoLabel = new JLabel("Upload Photo", SwingConstants.CENTER);
        photoLabel.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        photoLabel.setBounds(350, 80, 100, 120);
        add(photoLabel);

        JButton uploadBtn = new JButton("Upload");
        uploadBtn.setBounds(350, 210, 100, 25);
        add(uploadBtn);

        uploadBtn.addActionListener(e -> uploadPhoto());

        JButton loginBtn = new JButton("LOGIN");
        loginBtn.setBounds(180, 300, 120, 40);
        add(loginBtn);

        loginBtn.addActionListener(e -> {
            Student student = new Student(
                    nameField.getText(),
                    rollField.getText(),
                    emailField.getText(),
                    photoPath,
                    LocalTime.now().toString()
            );
            new DashboardUI(student);
            dispose();
        });

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    private void addLabel(String text, int y) {
        JLabel label = new JLabel(text);
        label.setBounds(50, y, 80, 25);
        add(label);
    }

    private JTextField addTextField(int y) {
        JTextField tf = new JTextField();
        tf.setBounds(140, y, 180, 25);
        add(tf);
        return tf;
    }

    private void uploadPhoto() {
        JFileChooser chooser = new JFileChooser();
        if (chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            File file = chooser.getSelectedFile();
            photoPath = file.getAbsolutePath();
            ImageIcon icon = new ImageIcon(
                    new ImageIcon(photoPath).getImage()
                            .getScaledInstance(100, 120, Image.SCALE_SMOOTH));
            photoLabel.setIcon(icon);
            photoLabel.setText("");
        }
    }
}

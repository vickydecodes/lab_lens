package report;

import model.Student;

import java.io.FileWriter;
import java.util.List;

public class Report {

    public static void generate(Student s, List<String> logs) {
        try {
            FileWriter fw = new FileWriter("LabActivityReport.txt");

            fw.write("SMART LAB ACTIVITY REPORT\n\n");
            fw.write("Name: " + s.name + "\n");
            fw.write("Roll No: " + s.rollNo + "\n");
            fw.write("Email: " + s.email + "\n");
            fw.write("Login Time: " + s.loginTime + "\n");
            fw.write("Logout Time: " + s.logoutTime + "\n\n");

            fw.write("APPLICATION USAGE LOG:\n");
            for (String log : logs) fw.write(log + "\n");

            fw.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

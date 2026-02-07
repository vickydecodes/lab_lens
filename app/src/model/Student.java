package model;

public class Student {
    public String name;
    public String rollNo;
    public String email;
    public String photoPath;
    public String loginTime;
    public String logoutTime;

    public Student(String name, String rollNo, String email, String photoPath, String loginTime) {
        this.name = name;
        this.rollNo = rollNo;
        this.email = email;
        this.photoPath = photoPath;
        this.loginTime = loginTime;
    }
}

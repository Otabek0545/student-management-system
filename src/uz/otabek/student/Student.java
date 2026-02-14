package uz.otabek.student;

public class Student {

    private String name;
    private int studentId;
    private double gpa;
    private String major;

    public Student(String name, int studentId, double gpa, String major) {
        this.name = name;
        this.studentId = studentId;
        setGpa(gpa);
        this.major = major;
    }

    public String getName() {
        return name;
    }

    public int getStudentId() {
        return studentId;
    }

    public double getGpa() {
        return gpa;
    }

    public String getMajor() {
        return major;
    }

    public void setGpa(double gpa) {
        if (gpa >= 0.0 && gpa <= 4.0) {
            this.gpa = gpa;
        } else {
            throw new IllegalArgumentException("GPA 0.0 dan 4.0 gacha bo'lishi kerak!");
        }
    }

    public void setMajor(String major) {
        this.major = major;
    }

    @Override
    public String toString() {
        return "ID: " + studentId +
                " | Ism: " + name +
                " | Yo'nalish: " + major +
                " | GPA: " + gpa;
    }
}

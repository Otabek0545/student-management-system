package uz.otabek.student;

import java.util.ArrayList;

public class StudentManager {

    private ArrayList<Student> students;

    public StudentManager() {
        students = new ArrayList<>();
    }

    public void addStudent(Student student) {
        for (Student s : students) {
            if (s.getStudentId() == student.getStudentId()) {
                System.out.println("Xato: Bu ID bilan talaba allaqachon mavjud!");
                return;
            }
        }
        students.add(student);
        System.out.println("Talaba muvaffaqiyatli qo'shildi!");
    }

    public Student findStudentById(int id) {
        for (Student s : students) {
            if (s.getStudentId() == id) {
                return s;
            }
        }
        return null;
    }

    public void removeStudent(int id) {
        Student student = findStudentById(id);
        if (student != null) {
            students.remove(student);
            System.out.println("Talaba muvaffaqiyatli o'chirildi!");
        } else {
            System.out.println("Talaba topilmadi!");
        }
    }

    public void displayAllStudents() {
        if (students.isEmpty()) {
            System.out.println("Hech qanday talaba yo'q!");
            return;
        }

        for (Student s : students) {
            System.out.println(s);
        }
    }

    public void findStudentByName(String name) {
        boolean found = false;

        for (Student s : students) {
            if (s.getName().toLowerCase().contains(name.toLowerCase())) {
                System.out.println(s);
                found = true;
            }
        }

        if (!found) {
            System.out.println("Mos talaba topilmadi!");
        }
    }

    public void updateGpa(int id, double newGpa) {
        Student student = findStudentById(id);

        if (student != null) {
            student.setGpa(newGpa);
            System.out.println("GPA muvaffaqiyatli yangilandi!");
        } else {
            System.out.println("Talaba topilmadi!");
        }
    }

    public void updateMajor(int id, String newMajor) {
        Student student = findStudentById(id);

        if (student != null) {
            student.setMajor(newMajor);
            System.out.println("Yo'nalish muvaffaqiyatli yangilandi!");
        } else {
            System.out.println("Talaba topilmadi!");
        }
    }

    public void calculateAverageGpa() {
        if (students.isEmpty()) {
            System.out.println("Talabalar mavjud emas!");
            return;
        }

        double sum = 0;

        for (Student s : students) {
            sum += s.getGpa();
        }

        double average = sum / students.size();
        System.out.printf("O'rtacha GPA: %.2f%n", average);
    }
}

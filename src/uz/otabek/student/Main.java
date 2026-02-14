package uz.otabek.student;

import java.util.Scanner;

public class Main {

    private static Scanner scanner = new Scanner(System.in);
    private static StudentManager manager = new StudentManager();

    public static void main(String[] args) {

        boolean running = true;

        while (running) {

            showMenu();
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:
                    addNewStudent();
                    break;

                case 2:
                    manager.displayAllStudents();
                    break;

                case 3:
                    findByIdMenu();
                    break;

                case 4:
                    findByNameMenu();
                    break;

                case 5:
                    updateGpaMenu();
                    break;

                case 6:
                    updateMajorMenu();
                    break;

                case 7:
                    removeStudentMenu();
                    break;

                case 8:
                    manager.calculateAverageGpa();
                    break;

                case 9:
                    running = false;
                    System.out.println("Dastur yakunlandi. Rahmat!");
                    break;

                default:
                    System.out.println("Noto'g'ri tanlov!");
            }
        }

        scanner.close();
    }

    private static void showMenu() {
        System.out.println("\n===== STUDENT MANAGEMENT MENU =====");
        System.out.println("1. Talaba qo'shish");
        System.out.println("2. Barcha talabalarni ko'rsatish");
        System.out.println("3. Talabani ID bo'yicha qidirish");
        System.out.println("4. Talabani ism bo'yicha qidirish");
        System.out.println("5. GPA'ni yangilash");
        System.out.println("6. Yo'nalishni yangilash");
        System.out.println("7. Talabani o'chirish");
        System.out.println("8. O'rtacha GPA hisoblash");
        System.out.println("9. Chiqish");
        System.out.print("Tanlovni kiriting: ");
    }

    private static void addNewStudent() {

        System.out.print("Ism: ");
        String name = scanner.nextLine();

        System.out.print("Student ID: ");
        int id = scanner.nextInt();

        System.out.print("GPA: ");
        double gpa = scanner.nextDouble();
        scanner.nextLine();

        System.out.print("Yo'nalish: ");
        String major = scanner.nextLine();

        try {
            Student student = new Student(name, id, gpa, major);
            manager.addStudent(student);
        } catch (IllegalArgumentException e) {
            System.out.println("Xatolik: " + e.getMessage());
        }
    }

    private static void findByIdMenu() {

        System.out.print("Student ID kiriting: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        Student student = manager.findStudentById(id);

        if (student != null) {
            System.out.println(student);
        } else {
            System.out.println("Talaba topilmadi!");
        }
    }

    private static void findByNameMenu() {

        System.out.print("Ism kiriting: ");
        String name = scanner.nextLine();

        manager.findStudentByName(name);
    }

    private static void updateGpaMenu() {

        System.out.print("Student ID: ");
        int id = scanner.nextInt();

        System.out.print("Yangi GPA: ");
        double gpa = scanner.nextDouble();
        scanner.nextLine();

        manager.updateGpa(id, gpa);
    }

    private static void updateMajorMenu() {

        System.out.print("Student ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Yangi yo'nalish: ");
        String major = scanner.nextLine();

        manager.updateMajor(id, major);
    }

    private static void removeStudentMenu() {

        System.out.print("Student ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        manager.removeStudent(id);
    }
}

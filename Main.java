
import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        System.out.print("Number of students: ");
        int n = sc.nextInt();

        while (n <= 0) {
            System.out.print("Enter positive number: ");
            n = sc.nextInt();
        }

        Student[] students = new Student[n];

        for (int i = 0; i < n; i++) {

            System.out.print("ID: ");
            int id = sc.nextInt();

            while (findStudent(students, id) != null) {
                System.out.print("ID used! Enter another: ");
                id = sc.nextInt();
            }

            System.out.print("Name: ");
            String name = sc.next();

            double math = grade("Math: ");
            double science = grade("Science: ");

            students[i] = new Student(id, name, math, science);
        }

        int choice = -1;

        while (choice != 0) {

            System.out.println("\n1 Display all");
            System.out.println("2 Search");
            System.out.println("3 Update");
            System.out.println("4 Highest average");
            System.out.println("5 Passed students");
            System.out.println("6 Pass/Fail");
            System.out.println("0 Exit");

            choice = sc.nextInt();

            if (choice == 1) {
                for (Student s : students)
                    s.displayInfo();
            }

            else if (choice == 2) {
                System.out.print("ID: ");
                Student s = findStudent(students, sc.nextInt());

                if (s != null) s.displayInfo();
                else System.out.println("Not found");
            }

            else if (choice == 3) {
                System.out.print("ID: ");
                Student s = findStudent(students, sc.nextInt());

                if (s != null) {
                    s.setMathGrade(grade("Math: "));
                    s.setScienceGrade(grade("Science: "));
                } else {
                    System.out.println("Not found");
                }
            }

            else if (choice == 4) {
                Student best = students[0];

                for (Student s : students) {
                    if (s.getAverage() > best.getAverage())
                        best = s;
                }

                best.displayInfo();
            }

            else if (choice == 5) {
                boolean found = false;

                for (Student s : students) {
                    if (s.getAverage() >= 60) {
                        s.displayInfo();
                        found = true;
                    }
                }

                if (!found) System.out.println("No students passed");
            }

            else if (choice == 6) {
                int pass = 0;
                int fail = 0;

                for (Student s : students) {
                    if (s.getStatus().equals("Pass")) pass++;
                    else fail++;
                }

                System.out.println("Passed: " + pass);
                System.out.println("Failed: " + fail);
            }
        }

        System.out.println("Goodbye!");
    }

    public static double grade(String message) {
        double g;

        do {
            System.out.print(message);
            g = sc.nextDouble();
        } while (g < 0 || g > 100);

        return g;
    }

    public static Student findStudent(Student[] students, int id) {
        for (Student s : students) {
            if (s != null && s.getId() == id)
                return s;
        }

        return null;
    }
}

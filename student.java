
import java.util.Scanner;

public class student {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        String[] students = new String[5];

        int[][] grades = new int[5][3];

        String[] subjects = {"Java", "Math", "English"};

        // Enter student names and grades
        for (int i = 0; i < 5; i++) {

            System.out.println("Enter student name:");
            students[i] = input.nextLine();

            for (int j = 0; j < 3; j++) {

                System.out.println("Enter " + subjects[j] + " grade:");

                grades[i][j] = input.nextInt();

                while (grades[i][j] < 0 || grades[i][j] > 100) {

                    System.out.println("Invalid grade. Enter again:");
                    grades[i][j] = input.nextInt();
                }
            }

            input.nextLine();
        }

        int choice;

        do {

            System.out.println("\n===== STUDENT MENU =====");
            System.out.println("1. Show All Students names");
            System.out.println("2. Show all Students grades");
            System.out.println("3. Search Student by name");
            System.out.println("4. Count Passed Students");
            System.out.println("5. Show Average for each subject");
            System.out.println("6. Show Highest grade in each subject");
            System.out.println("7. Show Letter Grades");
            System.out.println("0. Exit");

            System.out.print("Enter your choice: ");
            choice = input.nextInt();
            input.nextLine();

            switch (choice) {

                case 1:
                    showNames(students);
                    break;

                case 2:
                    showGrades(students, grades, subjects);
                    break;

                case 3:
                    searchStudent(input, students, grades, subjects);
                    break;

                case 4:
                    countPassed(grades, students);
                    break;

                case 5:
                    showAverage(grades, subjects);
                    break;

                case 6:
                    showHighest(grades, subjects);
                    break;

                case 7:
                    showLetterGrades(students, grades, subjects);
                    break;

                case 0:
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 0);

        input.close();
    }

    // show all student names
    public static void showNames(String[] students) {

        for (int i = 0; i < students.length; i++) {

            System.out.println(students[i]);
        }
    }

    // show all student grades
    public static void showGrades(String[] students,
                                  int[][] grades,
                                  String[] subjects) {

        for (int i = 0; i < students.length; i++) {

            System.out.println("\nStudent: " + students[i]);

            for (int j = 0; j < 3; j++) {

                System.out.println(subjects[j] + ": " + grades[i][j]);
            }
        }
    }

    // search student by name
    public static void searchStudent(Scanner input,
                                     String[] students,
                                     int[][] grades,
                                     String[] subjects) {

        System.out.print("Enter student name: ");
        String search = input.nextLine();

        boolean found = false;

        for (int i = 0; i < students.length; i++) {

            if (students[i].equalsIgnoreCase(search)) {

                System.out.println("Student: " + students[i]);

                for (int j = 0; j < 3; j++) {

                    System.out.println(subjects[j] + ": " + grades[i][j]);
                }

                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Student not found!");
        }
    }

    // count passed students
    public static void countPassed(int[][] grades, String[] students) {

        int count = 0;

        for (int i = 0; i < students.length; i++) {

            boolean passed = true;

            for (int j = 0; j < 3; j++) {

                if (grades[i][j] < 50) {
                    passed = false;
                }
            }

            if (passed) {
                count++;
            }
        }

        System.out.println("Passed students: " + count);
    }

    // Show average for each subject
    public static void showAverage(int[][] grades, String[] subjects) {

        for (int j = 0; j < 3; j++) {

            int sum = 0;

            for (int i = 0; i < 5; i++) {

                sum = sum + grades[i][j];
            }

            double average = sum / 5.0;

            System.out.println(subjects[j] + " Average: " + average);
        }
    }

    // Show highest grade in each subject
    public static void showHighest(int[][] grades, String[] subjects) {

        for (int j = 0; j < 3; j++) {

            int highest = grades[0][j];

            for (int i = 1; i < 5; i++) {

                if (grades[i][j] > highest) {

                    highest = grades[i][j];
                }
            }

            System.out.println(subjects[j] + " Highest grade: " + highest);
        }
    }

    // Convert grade to letter
    public static char getLetterGrade(int grade) {

        if (grade >= 85) {
            return 'A';
        } else if (grade >= 75) {
            return 'B';
        } else if (grade >= 65) {
            return 'C';
        } else if (grade >= 50) {
            return 'D';
        } else {
            return 'F';
        }
    }

    // Show letter grades
    public static void showLetterGrades(String[] students,
                                        int[][] grades,
                                        String[] subjects) {

        for (int i = 0; i < students.length; i++) {

            System.out.println("\nStudent: " + students[i]);

            for (int j = 0; j < 3; j++) {

                char letter = getLetterGrade(grades[i][j]);

                System.out.println(subjects[j] + ": " + letter);
            }
        }
    }
}

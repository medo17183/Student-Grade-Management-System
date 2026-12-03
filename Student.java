
public class Student {

    private final int id;
    private String name;
    private double mathGrade;
    private double scienceGrade;

    private static int studentCount = 0;

    // constructor 1
    public Student(int id, String name) {
        this(id, name, 0, 0);
    }

    // constructor 2
    public Student(int id, String name, double mathGrade, double scienceGrade) {
        this.id = id;
        this.name = name;
        setMathGrade(mathGrade);
        setScienceGrade(scienceGrade);
        studentCount++;
    }

    // getters
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getMathGrade() {
        return mathGrade;
    }

    public double getScienceGrade() {
        return scienceGrade;
    }

    public static int getStudentCount() {
        return studentCount;
    }

    // setters
    public void setMathGrade(double grade) {
        if (grade >= 0 && grade <= 100) {
            mathGrade = grade;
        } else {
            System.out.println("Invalid math grade!");
        }
    }

    public void setScienceGrade(double grade) {
        if (grade >= 0 && grade <= 100) {
            scienceGrade = grade;
        } else {
            System.out.println("Invalid science grade!");
        }
    }

    public double getAverage() {
        return (mathGrade + scienceGrade) / 2;
    }

    public String getStatus() {
        if (getAverage() >= 60) {
            return "Pass";
        }
        return "Fail";
    }

    public void displayInfo() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Math: " + mathGrade);
        System.out.println("Science: " + scienceGrade);
        System.out.println("Average: " + getAverage());
        System.out.println("Status: " + getStatus());
        System.out.println("-------------------");
    }
}

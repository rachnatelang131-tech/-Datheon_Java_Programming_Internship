
public class Main {

    public static void main(String[] args) {

        // Create GradeManager object
        GradeManager manager = new GradeManager();

        // Create students
        Student s1 = new Student(101, "Rahul");
        Student s2 = new Student(102, "Priya");
        Student s3 = new Student(103, "Amit");

        // Add students
        manager.addStudent(s1);
        manager.addStudent(s2);
        manager.addStudent(s3);

        // Record marks for Rahul
        manager.recordMarks(101, "Java", 85);
        manager.recordMarks(101, "Python", 90);
        manager.recordMarks(101, "DBMS", 80);

        // Record marks for Priya
        manager.recordMarks(102, "Java", 95);
        manager.recordMarks(102, "Python", 88);
        manager.recordMarks(102, "DBMS", 92);

        // Record marks for Amit
        manager.recordMarks(103, "Java", 75);
        manager.recordMarks(103, "Python", 80);
        manager.recordMarks(103, "DBMS", 85);

        // Display all students
        System.out.println("\n===== ALL STUDENTS =====");
        manager.displayAllStudents();

        // Generate report card
        manager.generateReportCard(101);
        manager.generateReportCard(102);

        // Display class average GPA
        System.out.printf("\nClass Average GPA: %.2f%n",
                manager.calculateClassAverage());

        // Display class median GPA
        System.out.printf("Class Median GPA: %.2f%n",
                manager.calculateClassMedian());
    }
}

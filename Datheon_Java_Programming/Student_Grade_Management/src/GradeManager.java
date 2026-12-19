
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;

public class GradeManager {

    private ArrayList<Student> students;

    // Constructor
    public GradeManager() {
        students = new ArrayList<>();
    }

    // 1. Add student
    public void addStudent(Student student) {

        for (int i = 0; i < students.size(); i++) {

            if (students.get(i).getId() == student.getId()) {
                System.out.println("Student ID already exists!");
                return;
            }
        }

        students.add(student);
        System.out.println("Student added successfully!");
    }

    // 2. Find student using ID
    public Student findStudent(int id) {

        for (int i = 0; i < students.size(); i++) {

            if (students.get(i).getId() == id) {
                return students.get(i);
            }
        }

        return null;
    }

    // 3. Record subject marks
    public void recordMarks(int id, String subject, double marks) {

        Student student = findStudent(id);

        if (student != null) {
            student.addMarks(subject, marks);
            System.out.println("Marks recorded successfully!");
        } else {
            System.out.println("Student not found!");
        }
    }

    // 4. Calculate individual GPA
    public double calculateGPA(Student student) {

        HashMap<String, Double> grades = student.getGrades();

        if (grades.isEmpty()) {
            return 0.0;
        }

        double total = 0;

        for (String subject : grades.keySet()) {
            total += grades.get(subject);
        }

        double average = total / grades.size();

        return average / 10;
    }

    // 5. Calculate class average GPA
    public double calculateClassAverage() {

        if (students.isEmpty()) {
            return 0.0;
        }

        double total = 0;
        int count = 0;

        for (int i = 0; i < students.size(); i++) {

            Student student = students.get(i);

            if (!student.getGrades().isEmpty()) {
                total += calculateGPA(student);
                count++;
            }
        }

        if (count == 0) {
            return 0.0;
        }

        return total / count;
    }

    // 6. Calculate class median GPA
    public double calculateClassMedian() {

        ArrayList<Double> gpaList = new ArrayList<>();

        for (int i = 0; i < students.size(); i++) {

            Student student = students.get(i);

            if (!student.getGrades().isEmpty()) {
                gpaList.add(calculateGPA(student));
            }
        }

        if (gpaList.isEmpty()) {
            return 0.0;
        }

        Collections.sort(gpaList);

        int size = gpaList.size();

        if (size % 2 == 1) {
            return gpaList.get(size / 2);
        } else {
            double middle1 = gpaList.get(size / 2 - 1);
            double middle2 = gpaList.get(size / 2);

            return (middle1 + middle2) / 2;
        }
    }

    // 7. Display all students
    public void displayAllStudents() {

        if (students.isEmpty()) {
            System.out.println("No students registered!");
            return;
        }

        System.out.println("-----------------------------------------------");
        System.out.println("ID       NAME                 GPA");
        System.out.println("-----------------------------------------------");

        for (int i = 0; i < students.size(); i++) {

            Student student = students.get(i);

            System.out.printf("%-8d %-20s %.2f%n",
                    student.getId(),
                    student.getName(),
                    calculateGPA(student));
        }

        System.out.println("-----------------------------------------------");
    }

    // 8. Generate student report card
    public void generateReportCard(int id) {

        Student student = findStudent(id);

        if (student == null) {
            System.out.println("Student not found!");
            return;
        }

        System.out.println("\n========== STUDENT REPORT CARD ==========");

        System.out.println("Student ID   : " + student.getId());
        System.out.println("Student Name : " + student.getName());

        System.out.println("-----------------------------------------");
        System.out.println("Subject                  Marks");
        System.out.println("-----------------------------------------");

        HashMap<String, Double> grades = student.getGrades();

        for (String subject : grades.keySet()) {

            System.out.printf("%-24s %.2f%n",
                    subject, grades.get(subject));
        }

        System.out.println("-----------------------------------------");

        System.out.printf("GPA: %.2f / 10.00%n",
                calculateGPA(student));

        System.out.println("=========================================");
    }
}

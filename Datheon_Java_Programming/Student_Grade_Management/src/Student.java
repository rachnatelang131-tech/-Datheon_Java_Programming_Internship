
import java.util.HashMap;

public class Student {

    private int id;
    private String name;
    private HashMap<String, Double> grades;

    // Constructor
    public Student(int id, String name) {
        this.id = id;
        this.name = name;
        this.grades = new HashMap<>();
    }

    // Get student ID
    public int getId() {
        return id;
    }

    // Get student name
    public String getName() {
        return name;
    }

    // Get student grades
    public HashMap<String, Double> getGrades() {
        return grades;
    }

    // Add subject marks
    public void addMarks(String subject, double marks) {
        grades.put(subject, marks);
    }
}

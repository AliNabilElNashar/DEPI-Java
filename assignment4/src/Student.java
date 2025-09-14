public class Student {
    // Attributes
    String name;
    int studentId;
    String major;
    double gpa;

    // Parameterized constructor
    public Student(String name, int studentId, String major) {
        this.name = name;
        this.studentId = studentId;
        this.major = major;
        this.gpa = 0.0; // default GPA
    }

    // Method to display student info
    public void displayStudentInfo() {
        System.out.println("===== Student Information =====");
        System.out.println("Name: " + name);
        System.out.println("Student ID: " + studentId);
        System.out.println("Major: " + major);
        System.out.println("GPA: " + gpa);
        System.out.println("===============================");
    }

    // Method to update GPA
    public void updateGpa(double newGpa) {
        System.out.println("Current GPA: " + gpa);
        gpa = newGpa;
        System.out.println("Updated GPA: " + gpa);
    }
}

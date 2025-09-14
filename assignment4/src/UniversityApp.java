public class UniversityApp {
    public static void main(String[] args) {
        // Create two students
        Student student1 = new Student("Ali Nabil", 101, "Computer Science");
        Student student2 = new Student("Sara Ahmed", 102, "Business Administration");

        // Display info
        student1.displayStudentInfo();
        student2.displayStudentInfo();

        // Update GPA for student1
        student1.updateGpa(3.75);
    }
}

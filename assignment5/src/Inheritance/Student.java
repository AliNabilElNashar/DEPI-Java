package Inheritance;

public class Student extends Person {
    // fields
    public String studentId;
    public char grade;

    // constructor
    public Student(String name, int age, String studentId, char grade) {
        super(name, age); // Call person constructor
        this.studentId = studentId;
        this.grade = grade;
    }

    // methods
    @Override
    public void displayInfo() {
        super.displayInfo(); // Call the method from the superclass
        System.out.println("Student ID: " + this.studentId+ ", grade: " + this.grade);
    }
    @Override
    public void clebrateBirthday() {
        super.clebrateBirthday(); // Call the method from the superclass
        System.out.println(this.studentId + " is now in grade " + this.grade + ".");
    }

    //spacific method for Student
    public void study() {
        System.out.println(this.name + "(ID: " + this.studentId + ") is studying.");
    }
}
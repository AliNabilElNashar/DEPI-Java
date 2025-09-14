package Inheritance;
public class Teacher extends Person {
    // fields
    public String employeeId;
    public String subject;

    // constructor for Teacher calling superclass constructor
    public Teacher(String name, int age, String employeeId, String subject) {
        super(name, age); // Call person constructor
        this.employeeId = employeeId;
        this.subject = subject;
    }

    // methods
    @Override
    public void displayInfo() {
        super.displayInfo(); // Call the method from the superclass
        System.out.println("Employee ID: " + this.employeeId + ", Subject: " + this.subject);
    }
    @Override
    public void clebrateBirthday() {
        super.clebrateBirthday(); // Call the method from the superclass
        System.out.println(this.employeeId + " is now teaching " + this.subject + ".");
    }
    // specific method for Teacher
    public void teach() {
        System.out.println(this.name + " (EmpID: " + this.employeeId + ") is teaching " + this.subject + ".");
    }

}
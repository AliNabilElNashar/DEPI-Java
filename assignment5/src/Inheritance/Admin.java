package Inheritance;

public class Admin extends Person{
    // fields
    public String adminId;
    public String department;

    // constructor for Admin calling superclass constructor
    public Admin(String name, int age, String adminId, String department) {
        super(name, age); // Call person constructor
        this.adminId = adminId;
        this.department = department;
    }
    // methods
    @Override
    public void displayInfo() {
        super.displayInfo(); // Call the method from the superclass
        System.out.println("Admin ID: " + this.adminId + ", Department: " + this.department);
    }
    @Override
    public void clebrateBirthday() {
        super.clebrateBirthday(); // Call the method from the superclass
        System.out.println(this.adminId + " is now managing the " + this.department + " department.");
    }
    // specific method for Admin
    public void manage() {
        System.out.println(this.name + " (Admin ID: " + this.adminId + ") is managing the " + this.department + " department.");
    }

}

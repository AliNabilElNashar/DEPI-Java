package Inheritance;

public class Main {
    public static void main(String[] args) {
        // Create instances of each class
        Teacher teacher = new Teacher("Ali", 30, "T123", "Math");
        Admin admin = new Admin("Mohamed", 40, "A456", "HR");
        Student student = new Student("Ahmed", 20, "S789", 'A');

        // Display information and birthday celebration for each person
        teacher.displayInfo();
        teacher.clebrateBirthday();
        teacher.teach(); // Cast to Teacher to call specific method

        System.out.println();

        admin.displayInfo();
        admin.clebrateBirthday();
        admin.manage(); // Cast to Admin to call specific method

        System.out.println();

        student.displayInfo();
        student.clebrateBirthday();
        student.study(); // Cast to Student to call specific method
    }
}

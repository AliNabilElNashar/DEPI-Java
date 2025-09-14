package Inheritance;

public abstract class Person {
    // fields
    public String name;
    public int age;

    // constructor
    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // methods
    public void displayInfo() {
        System.out.println("Name: " + name + ", Age: " + this.age);
    }

    public void clebrateBirthday() {
        this.age++;
        System.out.println(this.name + " is now " + this.age + " years old! Happy Birthday!");
    }
}

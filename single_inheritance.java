// Write a java program to demonstrate single inheritance using classes Person and Student.
class Person {
    String name;
    int age;
    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }
    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

class Student extends Person {
    String studentId;
    Student(String name, int age, String studentId) {
        super(name, age);
        this.studentId = studentId;
    }
    void display() {
        super.display();
        System.out.println("Student ID: " + studentId);
    }
    public static void main(String[] args) {
        Student student = new Student("Alice", 20, "S12345");
        student.display();
    }
}
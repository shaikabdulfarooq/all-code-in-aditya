class Student {
    String name;
    int age;
    String course;

    // Constructor 1: no arguments
    Student() {
        name = "Unknown";
        age = 0;
        course = "Not assigned";
    }

    // Constructor 2: with name and age
    Student(String name, int age) {
        this.name = name;
        this.age = age;
        this.course = "Not assigned";
    }

    // Constructor 3: with all three parameters
    Student(String name, int age, String course) {
        this.name = name;
        this.age = age;
        this.course = course;
    }

    void display() {
        System.out.println("Name: " + name + ", Age: " + age + ", Course: " + course);
    }
}

public class ConstructorOverloadingDemo {
    public static void main(String[] args) {
        Student s1 = new Student();
        Student s2 = new Student("Alice", 20);
        Student s3 = new Student("Bob", 21, "Java");

        s1.display();
        s2.display();
        s3.display();
    }
}

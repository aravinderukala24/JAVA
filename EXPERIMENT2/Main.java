package EXPERIMENT2;

class Student {
    int id;
    String name;
    double marks;

    // Constructor
    Student(int i, String n, double m) {
        id = i;
        name = n;
        marks = m;
    }

    // Display method
    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Marks: " + marks);
        System.out.println();
    }
}

public class Main {
    public static void main(String[] args) {

        // Creating objects
        Student s1 = new Student(101, "Arun", 85.5);
        Student s2 = new Student(102, "Bala", 90.0);
        Student s3 = new Student(103, "Charan", 78.5);

        // Displaying student details
        System.out.println("Student 1:");
        s1.display();

        System.out.println("Student 2:");
        s2.display();

        System.out.println("Student 3:");
        s3.display();
    }
}

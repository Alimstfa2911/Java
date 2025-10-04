import java.util.*;

class Student {
    private String name;
    private int age;
    private int rollNumber;

    public Student(String name, int age, int rollNumber) {
        this.name = name;
        this.age = age;
        this.rollNumber = rollNumber;
    }
    
    public void displayInfo() {
        System.out.println("Roll no: " + rollNumber + ", Name :" + name + ", Age :" + age);
    }

    public int getRollNumber() {
        return rollNumber;
    }
}

public class StudentManagement {
    public static void main(String args[]) {
        ArrayList<Student> students = new ArrayList<>();

        students.add(new Student("Alice", 10, 1));
        students.add(new Student("Bob", 12, 2));
        students.add(new Student("Charlie", 13, 3));
        
        for (Student s: students) {
            s.displayInfo();
        }
    }
}
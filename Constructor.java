// wap to demonstrate use of methods and constructor
class Student {
    int rollNo;
    String name;
    // Constructor
    Student(int r, String n) {
        rollNo = r;
        name = n;
    }
    // Method
    void display() {
        System.out.println("Roll No: " + rollNo);
        System.out.println("Name: " + name);
    }
}
public class Constructor  {
    public static void main(String[] args) {
        // Creating objects using constructor
        Student s1 = new Student(101, "Asmi");
        Student s2 = new Student(102, "Shiva");
        // Calling method
        s1.display();
        s2.display();
    }
}

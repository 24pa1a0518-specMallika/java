public class Student{
    String name;
    int age;
    Student() {
        name = "Unknown";
        age = 0;
    }
    Student(String n, int a) {
        name = n;
        age = a;
    }
    void display() {
        System.out.println("Name: " + name + ", Age: " + age);
    }
    public static void main(String[] args) {
        // Calling default constructor
        Student s1 = new Student();
        // Calling parameterized constructor
        Student s2 = new Student("Rahul", 18);

        s1.display();
        s2.display();
    }
}


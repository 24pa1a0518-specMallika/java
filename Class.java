import java.util.*;
class Student {
  void displayDetails(String name, int age) {
    System.out.println("Name: " + name);
    System.out.println("Age: " + age);
  }
}
class Class {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter name: ");
    String name = sc.nextLine();
    System.out.print("Enter age: ");
    int age = sc.nextInt();
  
    Student s = new Student();
    s.displayDetails(name, age);
  }
}
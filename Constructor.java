class Person{
    String name;
    int age;
    Person(String name,int age){
        this.name=name;
        this.age=age;
    }
    void displayDetails(){
        System.out.println("name :"+name);
         System.out.println("age :"+age);
    }
}
public class Constructor {
    public static void main(String[] args){
        Person p=new Person("bob",21);
        p.displayDetails();
    }
}

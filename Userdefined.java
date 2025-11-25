class MyException extends Exception {
    MyException(String msg) {
        super(msg);
    }
}

public class Userdefined{
    public static void main(String[] args) {
        try {
            int age = 15;
            if (age < 18)
                throw new MyException("Not eligible to vote!");
            System.out.println("Eligible to vote");
        } catch (MyException e) {
            System.out.println("Caught user-defined exception: " + e.getMessage());
        }
        System.out.println("Program continues...");
    }
}


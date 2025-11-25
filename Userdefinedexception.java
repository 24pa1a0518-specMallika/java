import java.util.*;
class MyException extends Exception{
    MyException(String msg){
        super(msg);
    }
}
public class Userdefinedexception {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        try{
            System.out.println("enter age: ");
            int age=sc.nextInt();
            if(age<18)
                throw new  MyException("below 18 not allowed");
            System.out.println("valid age!");
        }catch(MyException e){
             System.out.println("caught "+e.getMessage());
        }
    }
}

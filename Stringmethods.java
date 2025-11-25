import java.util.*;
public class Stringmethods {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        System.out.println("Original: " + s);
        System.out.println("Uppercase: " + s.toUpperCase());
        System.out.println("Lowercase: " + s.toLowerCase());
        System.out.println("Length: " + s.length());
        System.out.println("Concat: " + s.concat(" World"));
        System.out.println("Substring(1,4): " + s.substring(1,4));
        System.out.println("Starts with 'He'? " + s.startsWith("He"));
        System.out.println("Ends with 'lo'? " + s.endsWith("lo"));
        System.out.println("Character at index 1: " + s.charAt(1));
        System.out.println("Index of 'l': " + s.indexOf('l'));
        System.out.println("Last index of 'l': " + s.lastIndexOf('l'));
        System.out.println("Replace l → x: " + s.replace('l', 'x'));
}
}

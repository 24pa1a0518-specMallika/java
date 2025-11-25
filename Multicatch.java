import java.util.Scanner;

public class Multicatch{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            // Taking user input
            System.out.print("Enter two numbers: ");
            int a = sc.nextInt();
            int b = sc.nextInt();

            // Possible Arithmetic Exception
            int c = a / b;
            System.out.println("Result: " + c);
            // Possible ArrayIndexOutOfBoundsException
            int[] arr = {10, 20, 30};
            System.out.print("Enter array index: ");
            int index = sc.nextInt();
            System.out.println("Value at index " + index + ": " + arr[index]);

            // Possible NullPointerException
            String str = null;
            System.out.println("Length of string: " + str.length());
        }

        // Multiple catch blocks for different exceptions
        catch (ArithmeticException e) {
            System.out.println("Error: Division by zero is not allowed.");
        }
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Error: Invalid array index.");
        }
        catch (NullPointerException e) {
            System.out.println("Error: Null value encountered.");
        }
        // catch (Exception  e) {
        //     System.out.println("General Exception: " + e.getMessage());
        // }
        finally{
        System.out.println("Program completed successfully.");
    }
}
}



 
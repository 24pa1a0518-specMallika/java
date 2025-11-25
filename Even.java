import java.util.Scanner;
class Even{
    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
        System.out.print("enter a number");
        int n=sc.nextInt();
        if(n%2==0)
         System.out.print("even number\n");
        else
        System.out.print("odd number");

    }
}
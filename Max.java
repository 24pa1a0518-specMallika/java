import java.util.Scanner;
class Max{
    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        int c=sc.nextInt();
        if(a>b&&a>c)
         System.out.print("big is "+a);
         else if (b>c) 
         System.out.print("big is "+b);
         else
         System.out.print("big is "+c);  
    } 
}
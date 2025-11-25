import java.util.Scanner;
class Cal{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        int res=0;
        System.out.print("enetr choice(+,-,/,*,%,\\):");
        char ch=sc.next().charAt(0);
        switch(ch){
            case '+':System.out.print(a+b);
            break;
            case '-':System.out.print(a-b);
            break;
            case '*':System.out.print(a*b);
            break;
            case '/':System.out.print(a/b);
            break;
        default: System.out.print("wrong chice");

        }
    }
}
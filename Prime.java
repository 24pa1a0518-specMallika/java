import java.util.Scanner;
class Prime{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.print("enetr number ");
        int n=sc.nextInt();
        int count=0;
        for(int i=1;i<=n;i++){
            if(n%i==0)
            count++; 
        }
        if(count==2)
         System.out.print("prime num:"+n);
        else{
         System.out.print(" no prime: "+n);
        }
    }
}
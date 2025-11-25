import java.util.Scanner;
class P7{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int i,j,sum;
        for(i=1;i<=n;i++){
            for(j=1;j<=i;j++){
                int s=i+j;
                if(s%2==0){
                System.out.print("1");
                }
                else{
                    System.out.print("0");
                }
            }
            System.out.println();
         }  
    }
}

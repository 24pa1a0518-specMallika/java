import java.util.*;

public class Bubblesort {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter n value: ");
        int n = sc.nextInt();

        int a[] = new int[n];

        System.out.println("Enter elements:");
        for(int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        System.out.println("Before sort:");
        for(int i = 0; i < n; i++) {
            System.out.println(a[i]);
        }

        // Bubble Sort
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < n - i - 1; j++) {
                if(a[j] > a[j+1]) {
                    int temp = a[j];
                    a[j] = a[j+1];
                    a[j+1] = temp;
                }
            }
        }

        System.out.println("After sort:");
        for(int i = 0; i < n; i++) {
            System.out.println(a[i]);
        }
    }
}

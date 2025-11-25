import java.util.Random;

public class RandomNumbers{
    public static void main(String[] args) {
        Random rand = new Random();
        System.out.println("Five Random Integers (1–100):");
        for (int i = 0; i < 5; i++) {
            int num = rand.nextInt(100) + 1;
            System.out.println(num);
        }
    }
}

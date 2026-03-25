import java.util.Random;
import java.util.Scanner;
public class DieRollar {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Random rand = new Random();
        boolean keepPlaying = true;
        while (keepPlaying) {
            System.out.println("Roll      Die1      Die2      Die3      Sum");
            System.out.println("----------------------------------------------------------");
            for (int rollNum = 1; ; rollNum++) {
                int d1 = rand.nextInt(6) + 1;
                int d2 = rand.nextInt(6) + 1;
                int d3 = rand.nextInt(6) + 1;
                int sum = d1 + d2 + d3;
                System.out.printf("%4d %9d %9d %9d %8d%n", rollNum, d1, d2, d3, sum);
                if (d1 == d2 && d2 == d3) {
                    System.out.println("\n yay! tripple in " + rollNum + " rolls.");
                    break;
                }
            }
            System.out.println("again (y/n): ");
            String choice = input.next();
            if (choice.equals("n") || choice.equals("N")) {
                keepPlaying = false;
            }
            System.out.println();
        }
        System.out.println("why leave :(");
        input.close();
    }
}
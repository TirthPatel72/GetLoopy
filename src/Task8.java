import java.util.Random;

public class Task8 {
    public static void main(String[] args) {
        Random rand = new Random();

        int die1 =0;
        int die2 =1;
        int die3 =2;

        int dieRoll = die1 + die2 + die3;
        int sum =0;

        System.out.println("Roll: Die1 Die2 Die3 Sum");
        System.out.println("----------------------------");

        while (die1 != die2 || die1 != die3 || die2 != die3) {
            die1 = rand.nextInt(6) + 1; // 0-5 + 1 is 1-6
            die2 = rand.nextInt(6) + 1;
            die3 = rand.nextInt(6) + 1;
            dieRoll = die1 + die2 + die3;
            sum += dieRoll;

            System.out.printf("Roll: %-5d %3d %5d %5d %5d\n", (sum / dieRoll), die1, die2, die3, dieRoll);
        };
        System.out.println("-----------------------------");
    }
}

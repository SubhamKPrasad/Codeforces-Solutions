import java.util.*;

public class ALegs {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            int cows = n / 4;
            int remainingLegs = n % 4;
            int chicken = remainingLegs / 2;
            int animals = cows + chicken;
            System.out.println(animals);
        }

    }
}
import java.util.*;

public class ATheatreSquare {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long n = sc.nextLong();
        long m = sc.nextLong();
        long a = sc.nextLong();

        long flagstonesX = (n + a - 1) / a;
        long flagstoneY = (m + a - 1) / a;

        long totalFlagstones = flagstoneY * flagstonesX;
        System.out.println(totalFlagstones);
    }
}
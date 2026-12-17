import java.util.*;

public class AInsertANumber {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            int x = sc.nextInt();
            long maxStart = x;
            long costStart = x;
            long maxOriginal = 0;
            long costOriginal = 0;
            for (int i = 0; i < n; i++) {
                int a = sc.nextInt();
                maxStart = Math.max(maxStart, a);
                costStart += maxStart;
                maxOriginal = Math.max(maxOriginal, a);
                costOriginal += maxOriginal;

                long costEnd = costOriginal
                        + Math.max(maxOriginal, x);

                long ans = Math.max(costStart, costEnd);

                System.out.print(ans + " ");
            }
            System.out.println();
        }
    }
}
import java.util.*;

public class ATiredKnights {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            int z = Integer.MIN_VALUE;
            for (int i = 0; i < n; i++) {
                int a = sc.nextInt();
                if (i == 0 || i == n - 1) {
                    z = Math.max(z, a - 1);
                } else {
                    z = Math.max(z, a - 2);
                }
            }
            System.out.println(z);
        }
    }
}
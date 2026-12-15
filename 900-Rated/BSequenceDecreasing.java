import java.util.*;

public class BSequenceDecreasing {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            int[] a = new int[n];

            for (int i = 0; i < n; i++) {
                a[i] = sc.nextInt();
            }

            Arrays.sort(a);

            boolean possible = false;

            for (int i = 0; i < n; i++) {
                int count = n - i;

                if (count >= a[i] + 1) {
                    possible = true;
                    break;
                }
            }

            if (possible) {
                System.out.println(n);
            } else {
                System.out.println(0);
            }
        }
        sc.close();
    }
}
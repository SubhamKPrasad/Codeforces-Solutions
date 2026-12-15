import java.util.*;

public class ASubsetSelecting {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt())
            return;
        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            int k = sc.nextInt();

            int[] count = new int[n + 2];
            for (int i = 0; i < n; i++) {
                int a = sc.nextInt();
                if (a <= n) {
                    count[a]++;
                }
            }

            int avail = 0;
            int mex = 0;
            for (int i = 0; i <= n; i++) {
                avail += count[i];
                if (count[i] >= 1 && avail >= k) {
                    avail -= k;
                    mex++;
                } else {
                    break;
                }
            }
            System.out.println(mex);
        }
        sc.close();
    }
}
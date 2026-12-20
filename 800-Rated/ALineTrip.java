import java.util.*;

public class ALineTrip {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            int x = sc.nextInt();

            int prev = 0;
            int ans = 0;
            for (int i = 0; i < n; i++) {
                int curr = sc.nextInt();
                int gap = curr - prev;
                if (gap > ans) {
                    ans = gap;
                }
                prev = curr;
            }
            int lastGap = 2 * (x - prev);
            if (lastGap > ans) {
                ans = lastGap;
            }
            System.out.println(ans);
        }
    }
}
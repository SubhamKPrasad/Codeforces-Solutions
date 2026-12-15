import java.util.HashMap;
import java.util.Scanner;

public class SubArrays {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            int k = sc.nextInt();
            long[] rem = new long[n + 1];
            rem[0] = 0;
            long sum = 0;
            for (int i = 1; i <= n; i++) {
                sum += sc.nextLong();
                rem[i] = sum % k;
            }
            HashMap<Long, Integer> map = new HashMap<>();
            long ans = 0;
            for (int end = k + 1; end <= n; end++) {
                long validStartRem = rem[end - k - 1];
                map.put(validStartRem, map.getOrDefault(validStartRem, 0) + 1);
                ans += map.getOrDefault(rem[end], 0);
            }
            System.out.println(ans);

        }
        sc.close();
    }
}

import java.util.Scanner;

public class ReplaceAndCompress {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            String s = sc.next();
            int n = s.length();
            int ans = 1;
            boolean canIncrease = false, canDecrease = false;
            for (int i = 1; i <= n - 2; i++) {
                if (s.charAt(i - 1) == s.charAt(i) && s.charAt(i) == s.charAt(i + 1)) {
                    canIncrease = true;
                }
                if (s.charAt(i - 1) != s.charAt(i) && s.charAt(i) != s.charAt(i + 1)) {
                    canDecrease = true;
                }
            }
            if (canIncrease) {
                ans++;
            }
            if (canDecrease) {
                ans++;
            }
            System.out.println(ans);
        }
        sc.close();
    }
}

import java.util.*;

public class wayToLongwords {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            String s = sc.next();
            int len = s.length();
            if (len > 10) {
                char first = s.charAt(0);
                char last = s.charAt(len - 1);
                int middleCnt = len - 2;
                System.out.println("" + first + middleCnt + last);
            } else {
                System.out.println(s);
            }
        }
         sc.close();
    }
}
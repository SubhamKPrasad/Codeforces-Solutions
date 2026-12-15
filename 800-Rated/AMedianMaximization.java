import java.util.*;

public class AMedianMaximization {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-->0){
            int n = sc.nextInt();
            int s = sc.nextInt();

            int k = (n/2) + 1;
            int ans = s/k;

            System.out.println(ans);
        }
    }
}
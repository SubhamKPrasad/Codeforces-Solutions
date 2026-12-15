import java.util.*;

public class ANewYearAndHurry {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int k = sc.nextInt();
        int availableTime = 240 - k;

        int totalTime = 0;
        int count = 0;
        
        for (int i = 1; i <= n; i++) {
            int problemTime = 5 * i;
            totalTime = totalTime + problemTime;
            if (totalTime > availableTime) {
                break;
            } else {
                count++;
            }

        }
        System.out.println(count);
    }
}
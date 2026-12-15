import java.util.*;

public class APetyaAndStrings {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s1 = sc.nextLine();
        String s2 = sc.nextLine();
        int ans = 0;

        for (int i = 0; i < s1.length(); i++) {

            char a = Character.toLowerCase(s1.charAt(i));
            char b = Character.toLowerCase(s2.charAt(i));

            if (a < b) {
                ans = -1;
                break;
            } else if (a > b) {
                ans = 1;
                break;
            }
        }

        System.out.println(ans);
    }

}
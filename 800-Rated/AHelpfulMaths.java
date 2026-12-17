import java.util.*;

public class AHelpfulMaths {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();

        String[] numbers = s.split("\\+");

        Arrays.sort(numbers);

        System.out.println(String.join("+", numbers));

        sc.close();
    }
}
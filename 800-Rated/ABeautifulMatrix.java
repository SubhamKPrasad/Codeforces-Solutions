import java.util.*;
public class ABeautifulMatrix {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int row = 0;
        int col = 0;

        for(int i = 1; i<= 5; i++){
            for(int j = 1; j<= 5; j++){
                int value = sc.nextInt();
                if(value == 1){
                    row = i;
                    col = j;
                }
            }
        }
        int minMoves = Math.abs(row-3) + Math.abs(col - 3);
        System.out.println(minMoves);
    }
}
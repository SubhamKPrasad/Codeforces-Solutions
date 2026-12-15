import java.util.*;
public class HalloumiBoxes {
    public static void main(String []args){
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while(t-- > 0){
            int n = sc.nextInt();
            int k = sc.nextInt();
            int [] arr = new int[n];
            for(int i = 0; i<n; i++){
                arr[i] = sc.nextInt();
            }
            boolean isSorted = true;
            for(int i = 0; i<n-1;i++){
                if(arr[i]> arr[i+1]){
                    isSorted = false;
                    break;
                }
            }

            if(k>=2 || isSorted){
                System.out.println("YES");
            }else{
                System.out.println("NO");
            }
        }
        sc.close();
    }
}

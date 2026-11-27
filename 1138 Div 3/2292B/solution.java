import java.util.*;
public class solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-->0){
            int n = sc.nextInt();
            int k = sc.nextInt();
            int p = sc.nextInt();
            int[] arr = new int[n];
            long sum = 0;
            for(int i = 0;i<arr.length;i++){
                arr[i] = sc.nextInt();
            }
            Arrays.sort(arr);
            for(int i = 0;i<k;i++){
                sum+=arr[i];
            }
            long max = Math.max(sum,p);
            int left = k;
            sum = 0;
            for(int i = k;i<arr.length;i++){
                sum+=arr[i];
                int w = i-left+1;
                if(w==k){
                    max+=Math.max(sum,p);
                    left = i+1;
                    sum = 0;
                }
            }
            max+=sum;
            System.out.println(max);
        }
    }
}

import java.util.*;
public class solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-->0){
            int n =  sc.nextInt();
            sc.nextLine();
            StringBuilder sb = new StringBuilder(sc.nextLine());
            int right = n-2;
            while(right>=0){
                if(sb.charAt(right)!=sb.charAt(right+1)){
                    while( sb.length()-1!=right && sb.charAt(right)!=sb.charAt(right+1)){
                        sb.deleteCharAt(right+1);
                    }
                }
                right--;
            }
            System.out.println(sb.length());
        }
        sc.close();
    }
}

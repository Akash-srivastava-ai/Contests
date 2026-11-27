import java.util.*;
public class solution {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-->0){
            int l = sc.nextInt();
            int a = sc.nextInt();
            int b = sc.nextInt();
            Set<Integer> p1 = new HashSet<>();
            Set<Integer> p2 = new HashSet<>();
            int m = 2;
            int n = 2;
            while(p1.add((m++)*a%l)){
            }
            while(p2.add((n++)*b%l)){
            }
            int c = 0;
            for(int i : p1){
                for(int j : p2){
                    if(i==j){
                        c++;
                        break;
                    }
                }
            }
            System.out.println(c);
        }
    }
}

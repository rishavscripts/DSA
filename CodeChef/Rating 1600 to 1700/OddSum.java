import java.util.*;
public class OddSum {
    static Scanner sc = new Scanner(System.in);

    public static void main (String[] args) throws java.lang.Exception
    {
        if (!sc.hasNextInt()) return;
        int t = sc.nextInt();
        
        StringBuilder sb = new StringBuilder();
        
        while (t-- > 0) {
            long n = sc.nextLong();
            
            long ans;
            if (n == 1) {
                ans = 1;
            } else {
                ans = 1 + (n - 1) * (n - 2);
            }
            
            sb.append(ans).append("\n");
        }
        
        // Print all outputs at once for better performance
        System.out.print(sb);
    }
}

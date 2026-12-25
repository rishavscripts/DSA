import java.util.Scanner;

public class ConsecutiveXor {
    static Scanner sc = new Scanner(System.in);

    public static void main (String[] args) throws java.lang.Exception
    {
        if (!sc.hasNextInt()) return;
        int t = sc.nextInt();
        
        StringBuilder sb = new StringBuilder();
        
        while (t-- > 0) {
            int n = sc.nextInt();
            int xorSum = 0;
            
            for (int i = 0; i < n; i++) {
                int a = sc.nextInt();
                xorSum ^= a;
            }
            
            // If N is odd, we can always make all elements equal.
            // If N is even, all elements can be made equal if and only if the total XOR sum is 0.
            if (n % 2 != 0 || xorSum == 0) {
                sb.append("YES\n");
            } else {
                sb.append("NO\n");
            }
        }
        
        System.out.print(sb);
    }
}

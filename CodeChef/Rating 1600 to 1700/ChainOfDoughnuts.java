import java.util.Arrays;
import java.util.Scanner;

public class ChainOfDoughnuts {
    static Scanner sc = new Scanner(System.in);

    public static void main (String[] args) throws java.lang.Exception
    {
        int t = sc.nextInt();
        
        StringBuilder sb = new StringBuilder();
        
        while (t-- > 0) {
          //  int n = sc.nextInt();
            int m = sc.nextInt();
            
            int[] chains = new int[m];
            for (int i = 0; i < m; i++) {
                chains[i] = sc.nextInt();
            }
            
            // Sort the chains in ascending order
            Arrays.sort(chains);
            
            int cuts = 0;
            int sum = 0;
            int i = 0;
            
            // Greedily take the smallest chains to use as connectors
            while (i < m) {
                sum += chains[i];
                if (sum + i >= m - 1) {
                    cuts = m - 1 - i;
                    break;
                }
                i++;
            }
            
            sb.append(cuts).append("\n");
        }
        
        System.out.print(sb);
    }
}

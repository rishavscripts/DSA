import java.util.Scanner;

public class ConstructArray {
    static Scanner sc = new Scanner(System.in);

    public static void main (String[] args) throws java.lang.Exception
    {
        // Check if there are test cases to process
        if (!sc.hasNextInt()) return;
        int t = sc.nextInt();
        
        while (t-- > 0) {
            int n = sc.nextInt();
            
            // If N is odd, it's impossible to construct a valid array
            if (n % 2 != 0) {
                System.out.println("-1");
                continue;
            }
            
            // For even N, construct the array using StringBuilder for fast output
            StringBuilder sb = new StringBuilder();
            sb.append("1 ");
            
            long use = -2;
            for (int i = 2; i < n; i++) {
                sb.append(use).append(" ");
                use *= -1; // Alternate between -2 and 2
            }
            sb.append("-1");
            
            System.out.println(sb.toString());
        }
    }
}

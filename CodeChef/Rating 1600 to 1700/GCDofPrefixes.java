import java.util.Scanner;

public class GCDofPrefixes {
    static Scanner sc = new Scanner(System.in);

    public static void main (String[] args) throws java.lang.Exception
    {
        // Check if there are test cases to process
        if (!sc.hasNextInt()) return;
        int T = sc.nextInt();

        while (T-- > 0) {
            int N = sc.nextInt();
            int[] B = new int[N];
            
            for (int i = 0; i < N; i++) {
                B[i] = sc.nextInt();
            }

            boolean possible = true;
            
            // Check the GCD property: B[i-1] must be divisible by B[i]
            for (int i = 1; i < N; i++) {
                if (B[i - 1] % B[i] != 0) {
                    possible = false;
                    break;
                }
            }

            if (possible) {
                // If valid, array A can simply be the array B itself
                StringBuilder sb = new StringBuilder();
                for (int i = 0; i < N; i++) {
                    sb.append(B[i]).append(i == N - 1 ? "" : " ");
                }
                System.out.println(sb.toString());
            } else {
                // If the condition fails, it's impossible to form array A
                System.out.println(-1);
            }
        }
    }
}

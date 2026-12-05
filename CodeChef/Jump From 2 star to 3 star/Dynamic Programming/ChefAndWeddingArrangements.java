import java.util.Arrays;
import java.util.Scanner;

public class ChefAndWeddingArrangements {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int T = sc.nextInt();

        while (T-- > 0) {

            int n = sc.nextInt();
            int k = sc.nextInt();

            int[] f = new int[n + 1];

            for (int i = 1; i <= n; i++) {
                f[i] = sc.nextInt();
            }

            int[][] conflict = new int[n + 1][n + 1];

            for (int l = 1; l <= n; l++) {

                int[] freq = new int[101];
                int cost = 0;

                for (int r = l; r <= n; r++) {

                    int x = f[r];
                    freq[x]++;

                    if (freq[x] == 2) {
                        cost += 2;
                    } else if (freq[x] > 2) {
                        cost += 1;
                    }

                    conflict[l][r] = cost;
                }
            }

            int[] dp = new int[n + 1];
            Arrays.fill(dp, Integer.MAX_VALUE);

            dp[0] = 0;

            for (int i = 1; i <= n; i++) {

                for (int j = 1; j <= i; j++) {

                    dp[i] = Math.min(
                            dp[i],
                            dp[j - 1] + k + conflict[j][i]
                    );
                }
            }

            System.out.println(dp[n]);
        }
    }
}

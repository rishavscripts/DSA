import java.util.Scanner;

public class DishDistribution {
    static final long MOD = 1000000007L;
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int T = sc.nextInt();

        while (T-- > 0) {

            int n = sc.nextInt(); // dishes
            int m = sc.nextInt(); // cooks

            int[] x = new int[m + 1];
            int[] y = new int[m + 1];

            for (int i = 1; i <= m; i++) {
                x[i] = sc.nextInt();
                y[i] = sc.nextInt();
            }

            long[][] dp = new long[m + 1][n + 1];
            dp[0][0] = 1;

            for (int i = 1; i <= m; i++) {

                long[] prefix = new long[n + 1];
                prefix[0] = dp[i - 1][0];

                for (int j = 1; j <= n; j++) {
                    prefix[j] = (prefix[j - 1] + dp[i - 1][j]) % MOD;
                }

                for (int dishes = 0; dishes <= n; dishes++) {

                    int left = dishes - y[i];
                    int right = dishes - x[i];

                    if (right < 0) continue;

                    long ways = prefix[right];

                    if (left > 0) {
                        ways = (ways - prefix[left - 1] + MOD) % MOD;
                    }

                    dp[i][dishes] = ways;
                }
            }

            System.out.println(dp[m][n]);
        }
    }
}

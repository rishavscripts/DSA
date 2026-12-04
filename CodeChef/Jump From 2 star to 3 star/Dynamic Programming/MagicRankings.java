import java.util.Arrays;
import java.util.Scanner;

public class MagicRankings {
    static Scanner sc = new Scanner(System.in);

    static int n;
    static int[][] s;

    static boolean possible(double avg) {

        double[][] dp = new double[n][n];

        for (int i = 0; i < n; i++) {
            Arrays.fill(dp[i], -1e18);
        }

        dp[0][0] = 0;

        for (int i = 0; i < n; i++) {

            for (int j = 0; j < n; j++) {

                if (i == 0 && j == 0) continue;

                double val;

                if ((i == 0 && j == 0) ||
                    (i == n - 1 && j == n - 1)) {
                    val = 0;
                } else {
                    val = s[i][j] - avg;
                }

                if (i > 0)
                    dp[i][j] = Math.max(dp[i][j],
                                        dp[i - 1][j] + val);

                if (j > 0)
                    dp[i][j] = Math.max(dp[i][j],
                                        dp[i][j - 1] + val);
            }
        }

        return dp[n - 1][n - 1] >= 0;
    }

    public static void main(String[] args) {

        int T = sc.nextInt();

        while (T-- > 0) {

            n = sc.nextInt();

            s = new int[n][n];

            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    s[i][j] = sc.nextInt();
                }
            }

            double lo = -2500;
            double hi = 2500;

            for (int it = 0; it < 70; it++) {

                double mid = (lo + hi) / 2.0;

                if (possible(mid))
                    lo = mid;
                else
                    hi = mid;
            }

            if (lo < 0) {
                System.out.println("Bad Judges");
            } else {
                System.out.printf("%.6f%n", lo);
            }
        }
    }
}

import java.util.Arrays;
import java.util.Scanner;

public class GravityGuy {
    static Scanner sc = new Scanner(System.in);
    static final int INF = (int)1e9;

    public static void main(String[] args) {

        int t = sc.nextInt();

        while (t-- > 0) {

            String l1 = sc.next();
            String l2 = sc.next();

            int n = l1.length();

            int[][] dp = new int[2][n];

            for (int i = 0; i < 2; i++) {
                Arrays.fill(dp[i], INF);
            }

            if (l1.charAt(0) == '.') dp[0][0] = 0;
            if (l2.charAt(0) == '.') dp[1][0] = 0;

            for (int col = 0; col < n; col++) {

                for (int lane = 0; lane < 2; lane++) {

                    if (dp[lane][col] == INF) continue;

                    String currLane = (lane == 0) ? l1 : l2;
                    String otherLane = (lane == 0) ? l2 : l1;

                    // same lane, next column
                    if (col + 1 < n &&
                            currLane.charAt(col + 1) == '.') {
                        dp[lane][col + 1] =
                                Math.min(dp[lane][col + 1],
                                         dp[lane][col]);
                    }

                    // switch at same column
                    if (otherLane.charAt(col) == '.') {
                        dp[1 - lane][col] =
                                Math.min(dp[1 - lane][col],
                                         dp[lane][col] + 1);
                    }

                    // switch and move to next column
                    if (col + 1 < n &&
                            otherLane.charAt(col + 1) == '.') {
                        dp[1 - lane][col + 1] =
                                Math.min(dp[1 - lane][col + 1],
                                         dp[lane][col] + 1);
                    }
                }
            }

            int ans = Math.min(dp[0][n - 1], dp[1][n - 1]);

            if (ans == INF) {
                System.out.println("No");
            } else {
                System.out.println("Yes");
                System.out.println(ans);
            }
        }
    }
}

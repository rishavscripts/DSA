import java.util.Scanner;

public class TheWhiteKnight {
    static Scanner sc = new Scanner(System.in);

    static final int[] dr = {-2, 2, -1, 1};
    static final int[] dc = {1, 1, 2, 2};

    public static void main(String[] args) {

        int t = sc.nextInt();

        while (t-- > 0) {

            int n = sc.nextInt();

            char[][] board = new char[n][n];

            int sr = 0, scCol = 0;

            for (int i = 0; i < n; i++) {

                String s = sc.next();

                for (int j = 0; j < n; j++) {

                    board[i][j] = s.charAt(j);

                    if (board[i][j] == 'K') {
                        sr = i;
                        scCol = j;
                    }
                }
            }

            int[][] dp = new int[n][n];

            for (int c = n - 1; c >= 0; c--) {

                for (int r = 0; r < n; r++) {

                    int curr = (board[r][c] == 'P') ? 1 : 0;

                    int best = 0;

                    for (int k = 0; k < 4; k++) {

                        int nr = r + dr[k];
                        int nc = c + dc[k];

                        if (nr >= 0 && nr < n && nc < n) {
                            best = Math.max(best, dp[nr][nc]);
                        }
                    }

                    dp[r][c] = curr + best;
                }
            }

            System.out.println(dp[sr][scCol]);
        }
    }
}

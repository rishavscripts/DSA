import java.util.Scanner;

public class MaximalCrosses {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int n = sc.nextInt();

        char[][] a = new char[n][n];

        for (int i = 0; i < n; i++) {
            a[i] = sc.next().toCharArray();
        }

        int[][] left = new int[n][n];
        int[][] right = new int[n][n];
        int[][] up = new int[n][n];
        int[][] down = new int[n][n];

        int[][] diag1U = new int[n][n];
        int[][] diag1D = new int[n][n];

        int[][] diag2U = new int[n][n];
        int[][] diag2D = new int[n][n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {

                if (a[i][j] == 'X') {

                    left[i][j] = 1;
                    up[i][j] = 1;
                    diag1U[i][j] = 1;
                    diag2U[i][j] = 1;

                    if (j > 0)
                        left[i][j] += left[i][j - 1];

                    if (i > 0)
                        up[i][j] += up[i - 1][j];

                    if (i > 0 && j > 0)
                        diag1U[i][j] += diag1U[i - 1][j - 1];

                    if (i > 0 && j + 1 < n)
                        diag2U[i][j] += diag2U[i - 1][j + 1];
                }
            }
        }

        for (int i = n - 1; i >= 0; i--) {
            for (int j = n - 1; j >= 0; j--) {

                if (a[i][j] == 'X') {

                    right[i][j] = 1;
                    down[i][j] = 1;
                    diag1D[i][j] = 1;
                    diag2D[i][j] = 1;

                    if (j + 1 < n)
                        right[i][j] += right[i][j + 1];

                    if (i + 1 < n)
                        down[i][j] += down[i + 1][j];

                    if (i + 1 < n && j + 1 < n)
                        diag1D[i][j] += diag1D[i + 1][j + 1];

                    if (i + 1 < n && j > 0)
                        diag2D[i][j] += diag2D[i + 1][j - 1];
                }
            }
        }

        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < n; i++) {

            for (int j = 0; j < n; j++) {

                int ans = 0;

                if (a[i][j] == 'X') {

                    int horizontal = left[i][j] + right[i][j] - 1;
                    int vertical = up[i][j] + down[i][j] - 1;
                    int diagonal1 = diag1U[i][j] + diag1D[i][j] - 1;
                    int diagonal2 = diag2U[i][j] + diag2D[i][j] - 1;

                    ans = Math.max(
                            Math.max(horizontal, vertical),
                            Math.max(diagonal1, diagonal2)
                    );
                }

                if (j > 0) sb.append(" ");
                sb.append(ans);
            }

            sb.append("\n");
        }

        System.out.print(sb);
    }
}

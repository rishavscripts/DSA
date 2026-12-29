import java.util.Scanner;

public class DevuAndPerfume {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int t = sc.nextInt();

        while (t-- > 0) {

            int n = sc.nextInt();
            int m = sc.nextInt();

            int minRow = n;
            int maxRow = -1;

            int minCol = m;
            int maxCol = -1;

            for (int i = 0; i < n; i++) {

                String s = sc.next();

                for (int j = 0; j < m; j++) {

                    if (s.charAt(j) == '*') {

                        minRow = Math.min(minRow, i);
                        maxRow = Math.max(maxRow, i);

                        minCol = Math.min(minCol, j);
                        maxCol = Math.max(maxCol, j);
                    }
                }
            }

            if (maxRow == -1) {
                System.out.println(0);
            } else {

                int height = maxRow - minRow;
                int width = maxCol - minCol;

                int distance = Math.max(height, width);

                int ans = 1 + (distance + 1) / 2;

                System.out.println(ans);
            }
        }
    }
}

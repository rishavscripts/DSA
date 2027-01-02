import java.util.Scanner;

public class MinimumColoring {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int t = sc.nextInt();

        while (t-- > 0) {

            int n = sc.nextInt();
            int m = sc.nextInt();

            int x1 = sc.nextInt();
            int y1 = sc.nextInt();

            int x2 = sc.nextInt();
            int y2 = sc.nextInt();

            int p1 = (x1 + y1) % 2;
            int p2 = (x2 + y2) % 2;

            StringBuilder sb = new StringBuilder();

            for (int i = 1; i <= n; i++) {

                for (int j = 1; j <= m; j++) {

                    int color;

                    if (i == x2 && j == y2) {
                        color = 2;
                    } else if ((i + j) % 2 == p1) {
                        color = 1;
                    } else if (p1 != p2) {
                        color = 2;
                    } else {
                        color = 3;
                    }

                    sb.append(color).append(" ");
                }

                sb.append("\n");
            }

            System.out.print(sb);
        }
    }
}

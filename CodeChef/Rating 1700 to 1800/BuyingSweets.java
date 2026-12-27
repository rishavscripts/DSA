import java.util.Arrays;
import java.util.Scanner;

public class BuyingSweets {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int t = sc.nextInt();

        while (t-- > 0) {

            int n = sc.nextInt();
            long r = sc.nextLong();

            long[] a = new long[n];
            long[] b = new long[n];

            for (int i = 0; i < n; i++) {
                a[i] = sc.nextLong();
            }

            for (int i = 0; i < n; i++) {
                b[i] = sc.nextLong();
            }

            long[][] sweets = new long[n][2];

            for (int i = 0; i < n; i++) {
                sweets[i][0] = a[i] - b[i];
                sweets[i][1] = a[i];
            }

            Arrays.sort(sweets, (x, y) ->
                Long.compare(x[0], y[0])
            );

            long ans = 0;

            for (int i = 0; i < n; i++) {

                long cost = sweets[i][0];
                long price = sweets[i][1];

                if (r >= price) {

                    long count = (r - price) / cost + 1;

                    ans += count;
                    r -= count * cost;
                }
            }

            System.out.println(ans);
        }
    }
}

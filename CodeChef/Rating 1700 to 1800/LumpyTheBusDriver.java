import java.util.Arrays;
import java.util.Scanner;

public class LumpyTheBusDriver {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int t = sc.nextInt();

        while (t-- > 0) {

            int n = sc.nextInt();
            long p = sc.nextLong();
            long q = sc.nextLong();

            long[] a = new long[n];

            for (int i = 0; i < n; i++) {
                a[i] = sc.nextLong();
            }

            Arrays.sort(a);

            int count = 0;

            for (int i = 0; i < n; i++) {

                long amount = a[i];

                long one = amount % 2;
                long two = amount / 2;

                if (one > p) {
                    continue;
                }

                if (two > q) {

                    long extra = two - q;

                    one += 2 * extra;
                    two = q;
                }

                if (one <= p && two <= q) {

                    p -= one;
                    q -= two;

                    count++;
                }
            }

            System.out.println(count);
        }
    }
}

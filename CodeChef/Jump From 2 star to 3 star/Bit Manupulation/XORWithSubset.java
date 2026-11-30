import java.util.Scanner;

public class XORWithSubset {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int t = sc.nextInt();

        while (t-- > 0) {

            int n = sc.nextInt();
            long k = sc.nextLong();

            long[] basis = new long[11]; // Ai <= 1000

            for (int i = 0; i < n; i++) {

                long x = sc.nextLong();

                for (int bit = 10; bit >= 0; bit--) {

                    if (((x >> bit) & 1) == 0) {
                        continue;
                    }

                    if (basis[bit] == 0) {
                        basis[bit] = x;
                        break;
                    }

                    x ^= basis[bit];
                }
            }

            long ans = k;

            for (int bit = 10; bit >= 0; bit--) {

                if ((ans ^ basis[bit]) > ans) {
                    ans ^= basis[bit];
                }
            }

            System.out.println(ans);
        }
    }
}

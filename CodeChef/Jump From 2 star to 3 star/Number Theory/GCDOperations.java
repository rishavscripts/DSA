import java.util.Scanner;

public class GCDOperations {
    static Scanner sc = new Scanner(System.in);

    static long gcd(long a, long b) {
        while (b != 0) {
            long t = a % b;
            a = b;
            b = t;
        }
        return a;
    }

    static long lcm(long a, long b) {
        return a / gcd(a, b) * b;
    }

    public static void main(String[] args) {

        int T = sc.nextInt();

        while (T-- > 0) {

            int n = sc.nextInt();

            long[] b = new long[n + 2];

            for (int i = 1; i <= n; i++) {
                b[i] = sc.nextLong();
            }

            b[0] = 1;
            b[n + 1] = 1;

            boolean ok = true;

            for (int i = 1; i <= n; i++) {

                long need = gcd(
                        lcm(b[i - 1], b[i]),
                        lcm(b[i], b[i + 1])
                );

                if (need != b[i]) {
                    ok = false;
                    break;
                }
            }

            System.out.println(ok ? "YES" : "NO");
        }
    }
}

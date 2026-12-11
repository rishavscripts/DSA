import java.util.Scanner;

public class GcdQueries {
    static Scanner sc = new Scanner(System.in);

    static int gcd(int a, int b) {
        while (b != 0) {
            int temp = a % b;
            a = b;
            b = temp;
        }
        return a;
    }

    public static void main(String[] args) {

        int t = sc.nextInt();

        while (t-- > 0) {

            int n = sc.nextInt();
            int q = sc.nextInt();

            int[] a = new int[n + 2];
            int[] prefix = new int[n + 2];
            int[] suffix = new int[n + 2];

            for (int i = 1; i <= n; i++) {
                a[i] = sc.nextInt();
            }

            for (int i = 1; i <= n; i++) {
                prefix[i] = gcd(prefix[i - 1], a[i]);
            }

            for (int i = n; i >= 1; i--) {
                suffix[i] = gcd(suffix[i + 1], a[i]);
            }

            StringBuilder sb = new StringBuilder();

            while (q-- > 0) {

                int l = sc.nextInt();
                int r = sc.nextInt();

                sb.append(gcd(prefix[l - 1], suffix[r + 1]))
                  .append("\n");
            }

            System.out.print(sb);
        }
    }
}

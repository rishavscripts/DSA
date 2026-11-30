import java.util.Scanner;

public class MaximumDamage {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int t = sc.nextInt();

        while (t-- > 0) {

            int n = sc.nextInt();

            long[] a = new long[n];

            for (int i = 0; i < n; i++) {
                a[i] = sc.nextLong();
            }

            StringBuilder sb = new StringBuilder();

            for (int i = 0; i < n; i++) {

                long ans;

                if (i == 0) {
                    ans = a[0] & a[1];
                } else if (i == n - 1) {
                    ans = a[n - 2] & a[n - 1];
                } else {
                    ans = Math.max(
                            a[i - 1] & a[i],
                            a[i] & a[i + 1]
                    );
                }

                sb.append(ans).append(" ");
            }

            System.out.println(sb.toString().trim());
        }
    }
}

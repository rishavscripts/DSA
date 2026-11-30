import java.util.Scanner;

public class ChefAndEasyProblem {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int n = sc.nextInt();
        int q = sc.nextInt();

        int[][] pref = new int[31][n + 1];

        for (int i = 1; i <= n; i++) {

            int x = sc.nextInt();

            for (int bit = 0; bit < 31; bit++) {
                pref[bit][i] = pref[bit][i - 1];

                if ((x & (1 << bit)) != 0) {
                    pref[bit][i]++;
                }
            }
        }

        while (q-- > 0) {

            int l = sc.nextInt();
            int r = sc.nextInt();

            int len = r - l + 1;

            long ans = 0;

            for (int bit = 0; bit < 31; bit++) {

                int ones = pref[bit][r] - pref[bit][l - 1];
                int zeros = len - ones;

                if (zeros > ones) {
                    ans |= (1L << bit);
                }
            }

            System.out.println(ans);
        }
    }
}

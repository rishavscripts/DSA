import java.util.Scanner;

public class MysticalNumbers {
    static Scanner sc = new Scanner(System.in);

    static int highestBit(int x) {
        if (x == 0) {
            return 0;
        }

        return 32 - Integer.numberOfLeadingZeros(x);
    }

    public static void main(String[] args) {

        int t = sc.nextInt();

        while (t-- > 0) {

            int n = sc.nextInt();

            int[][] prefix = new int[32][n + 1];

            for (int i = 1; i <= n; i++) {

                int x = sc.nextInt();
                int bit = highestBit(x);

                for (int j = 0; j < 32; j++) {
                    prefix[j][i] = prefix[j][i - 1];
                }

                prefix[bit][i]++;
            }

            int q = sc.nextInt();

            StringBuilder sb = new StringBuilder();

            while (q-- > 0) {

                int l = sc.nextInt();
                int r = sc.nextInt();
                int x = sc.nextInt();

                int bit = highestBit(x);

                int same = prefix[bit][r]
                         - prefix[bit][l - 1];

                int ans = (r - l + 1) - same;

                sb.append(ans).append('\n');
            }

            System.out.print(sb);
        }
    }
}

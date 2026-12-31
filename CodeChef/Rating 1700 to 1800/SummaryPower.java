import java.util.Scanner;

public class SummaryPower {
     static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int t = sc.nextInt();

        while (t-- > 0) {

            int n = sc.nextInt();
            int k = sc.nextInt();

            String s = sc.next();

            long ans = 0;

            for (int i = 0; i < n - 1; i++) {

                if (s.charAt(i) != s.charAt(i + 1)) {

                    int count = Math.min(
                        Math.min(i + 1, k),
                        Math.min(n - k, n - i - 1)
                    );

                    ans += count;
                }
            }

            System.out.println(ans);
        }
    }
}

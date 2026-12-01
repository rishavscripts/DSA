import java.util.*;
public class CountKPrimes {
    static final int MAX = 100000;

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int[] factors = new int[MAX + 1];

        for (int i = 2; i <= MAX; i++) {

            if (factors[i] == 0) { // prime

                for (int j = i; j <= MAX; j += i) {
                    factors[j]++;
                }
            }
        }

        int[][] pref = new int[6][MAX + 1];

        for (int k = 1; k <= 5; k++) {

            for (int i = 1; i <= MAX; i++) {

                pref[k][i] = pref[k][i - 1];

                if (factors[i] == k) {
                    pref[k][i]++;
                }
            }
        }

        int t = sc.nextInt();

        while (t-- > 0) {

            int a = sc.nextInt();
            int b = sc.nextInt();
            int k = sc.nextInt();

            System.out.println(pref[k][b] - pref[k][a - 1]);
        }
    }
}

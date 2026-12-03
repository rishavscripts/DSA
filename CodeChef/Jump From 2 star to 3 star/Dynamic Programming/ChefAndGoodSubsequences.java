import java.util.HashMap;
import java.util.Scanner;

public class ChefAndGoodSubsequences {
    static final long MOD = 1000000007L;
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int n = sc.nextInt();
        int k = sc.nextInt();

        HashMap<Integer, Integer> freq = new HashMap<>();

        for (int i = 0; i < n; i++) {
            int x = sc.nextInt();
            freq.put(x, freq.getOrDefault(x, 0) + 1);
        }

        long[] dp = new long[k + 1];
        dp[0] = 1;

        for (int f : freq.values()) {

            for (int j = k; j >= 1; j--) {
                dp[j] = (dp[j] + dp[j - 1] * f) % MOD;
            }
        }

        long ans = 0;

        for (int j = 0; j <= k; j++) {
            ans = (ans + dp[j]) % MOD;
        }

        System.out.println(ans);
    }
}

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class LargestFamily {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int t = sc.nextInt();

        while (t-- > 0) {

            int n = sc.nextInt();

            HashMap<Integer, Integer> freq = new HashMap<>();

            for (int i = 0; i < n; i++) {
                int x = sc.nextInt();
                freq.put(x, freq.getOrDefault(x, 0) + 1);
            }

            long ans = 0;

            for (Map.Entry<Integer, Integer> entry : freq.entrySet()) {

                int x = entry.getKey();
                int cnt = entry.getValue();

                ans += (long)(cnt / (x + 1)) * (x + 1);
            }

            System.out.println(ans);
        }
    }
}

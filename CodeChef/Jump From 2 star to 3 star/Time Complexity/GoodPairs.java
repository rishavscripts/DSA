import java.util.HashMap;
import java.util.Scanner;

public class GoodPairs {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int t = sc.nextInt();

        while (t-- > 0) {

            int n = sc.nextInt();

            int[] a = new int[n];
            int[] b = new int[n];

            for (int i = 0; i < n; i++) {
                a[i] = sc.nextInt();
            }

            for (int i = 0; i < n; i++) {
                b[i] = sc.nextInt();
            }

            HashMap<Long, Integer> map = new HashMap<>();

            long count = 0;

            for (int i = 0; i < n; i++) {

                long pair = ((long) a[i] << 32) | b[i];

                long reverse = ((long) b[i] << 32) | a[i];

                count += map.getOrDefault(reverse, 0);

                map.put(pair, map.getOrDefault(pair, 0) + 1);
            }

            System.out.println(count);
        }
    }
}

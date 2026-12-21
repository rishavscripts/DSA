import java.util.HashMap;
import java.util.Scanner;

public class ListOfLists {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int t = sc.nextInt();

        while (t-- > 0) {

            int n = sc.nextInt();

            HashMap<Integer, Integer> map = new HashMap<>();

            int maxFreq = 0;

            for (int i = 0; i < n; i++) {

                int x = sc.nextInt();

                map.put(x, map.getOrDefault(x, 0) + 1);

                maxFreq = Math.max(maxFreq, map.get(x));
            }

            if (maxFreq == n) {
                System.out.println(0);
            } else if (maxFreq == 1) {
                System.out.println(-1);
            } else {
                System.out.println(n - maxFreq + 1);
            }
        }
    }
}

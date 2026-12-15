import java.util.HashMap;
import java.util.Scanner;

public class HighFrequency {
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

            int mx = 0;
            int secondMx = 0;

            for (int f : freq.values()) {

                if (f > mx) {
                    secondMx = mx;
                    mx = f;
                } else if (f > secondMx) {
                    secondMx = f;
                }
            }

            int answer = Math.max(secondMx, (mx + 1) / 2);

            System.out.println(answer);
        }
    }
}

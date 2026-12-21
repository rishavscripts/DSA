import java.util.ArrayList;
import java.util.Scanner;

public class SheokandAndNumber {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        ArrayList<Long> list = new ArrayList<>();

        for (int i = 0; i <= 30; i++) {
            for (int j = i + 1; j <= 30; j++) {
                long num = (1L << i) + (1L << j);
                list.add(num);
            }
        }

        int t = sc.nextInt();

        while (t-- > 0) {

            long n = sc.nextLong();
            long ans = Long.MAX_VALUE;

            for (long num : list) {
                ans = Math.min(ans, Math.abs(n - num));
            }

            System.out.println(ans);
        }
    }
}

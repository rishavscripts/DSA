import java.util.*;
public class SticksAndRectangles{

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int t = sc.nextInt();

        while (t-- > 0) {

            int n = sc.nextInt();

            int[] freq = new int[101];

            for (int i = 0; i < n; i++) {
                int x = sc.nextInt();
                freq[x]++;
            }

            int count = 0;

            for (int i = 1; i <= 100; i++) {
                if (freq[i] % 2 != 0) {
                    count++;
                }
            }

            int total = n + count;

            if (total % 4 != 0) {
                count += 2;
            }

            System.out.println(count);
        }
    }
}
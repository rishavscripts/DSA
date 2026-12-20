import java.util.Arrays;
import java.util.Scanner;

public class MedianofAdjacentMaximumNumbers {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int t = sc.nextInt();

        while (t-- > 0) {

            int n = sc.nextInt();

            int[] a = new int[2 * n];

            for (int i = 0; i < 2 * n; i++) {
                a[i] = sc.nextInt();
            }

            Arrays.sort(a);

            int median = a[n + n / 2];

            System.out.println(median);

            StringBuilder sb = new StringBuilder();

            for (int i = 0; i < n; i++) {
                sb.append(a[i]).append(" ");
                sb.append(a[n + i]).append(" ");
            }

            System.out.println(sb.toString().trim());
        }
    }
}

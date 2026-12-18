import java.util.*;
public class IncreasingDecreasing{
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int t = sc.nextInt();

        while (t-- > 0) {

            int n = sc.nextInt();
            int[] a = new int[n];

            for (int i = 0; i < n; i++) {
                a[i] = sc.nextInt();
            }

            Arrays.sort(a);

            boolean possible = true;

            for (int i = 0; i < n; i++) {

                if (i >= 2 && a[i] == a[i - 2]) {
                    possible = false;
                    break;
                }
            }

            if (n > 1 && a[n - 1] == a[n - 2]) {
                possible = false;
            }

            if (!possible) {
                System.out.println("NO");
                continue;
            }

            System.out.println("YES");

            StringBuilder sb = new StringBuilder();

            // Increasing part
            for (int i = 0; i < n; i++) {

                if (i == 0 || a[i] != a[i - 1]) {
                    sb.append(a[i]).append(" ");
                }
            }

            // Decreasing part (duplicates only)
            for (int i = n - 2; i >= 0; i--) {

                if (a[i] == a[i + 1]) {
                    sb.append(a[i]).append(" ");
                }
            }

            System.out.println(sb);
        }
    }
}
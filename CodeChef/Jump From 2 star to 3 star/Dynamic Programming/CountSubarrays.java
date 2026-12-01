import java.util.*;
public class CountSubarrays {
       static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int t = sc.nextInt();

        while (t-- > 0) {

            int n = sc.nextInt();

            long[] a = new long[n];

            for (int i = 0; i < n; i++) {
                a[i] = sc.nextLong();
            }

            long ans = 0;
            long len = 1;

            for (int i = 1; i < n; i++) {

                if (a[i] >= a[i - 1]) {
                    len++;
                } else {
                    ans += len * (len + 1) / 2;
                    len = 1;
                }
            }

            ans += len * (len + 1) / 2;

            System.out.println(ans);
        }
    }
}

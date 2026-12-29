import java.util.Scanner;

public class SpreadingCharges {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int t = sc.nextInt();

        while (t-- > 0) {

            int n = sc.nextInt();
            String s = sc.next();

            int[] left = new int[n];
            int[] right = new int[n];

            int last = -1;

            for (int i = 0; i < n; i++) {

                if (s.charAt(i) != '0') {
                    last = i;
                }

                left[i] = last;
            }

            last = -1;

            for (int i = n - 1; i >= 0; i--) {

                if (s.charAt(i) != '0') {
                    last = i;
                }

                right[i] = last;
            }

            int count = 0;

            for (int i = 0; i < n; i++) {

                if (s.charAt(i) != '0') {
                    continue;
                }

                int l = left[i];
                int r = right[i];

                if (l == -1 && r == -1) {
                    count++;
                } else if (l != -1 && r != -1) {

                    int d1 = i - l;
                    int d2 = r - i;

                    if (d1 == d2 && s.charAt(l) != s.charAt(r)) {
                        count++;
                    }
                }
            }

            System.out.println(count);
        }
    }
}

import java.util.Scanner;

public class KMEX {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int t = sc.nextInt();

        while (t-- > 0) {

            int n = sc.nextInt();
            int m = sc.nextInt();
            int k = sc.nextInt();

            int[] freq = new int[n + 1];

            int cntLess = 0;
            int cntGreater = 0;

            for (int i = 0; i < n; i++) {

                int x = sc.nextInt();

                if (x <= n) {
                    freq[x]++;
                }

                if (x < k) {
                    cntLess++;
                } else if (x > k) {
                    cntGreater++;
                }
            }

            boolean possible = true;

            for (int i = 0; i < k; i++) {
                if (freq[i] == 0) {
                    possible = false;
                    break;
                }
            }

            if (!possible || m < k) {
                System.out.println("NO");
                continue;
            }

            int extraNeeded = m - k;
            int available = (cntLess - k) + cntGreater;

            if (extraNeeded <= available) {
                System.out.println("YES");
            } else {
                System.out.println("NO");
            }
        }
    }
}

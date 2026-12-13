import java.util.Scanner;

public class SayNoToDrugs {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int t = sc.nextInt();

        while (t-- > 0) {

            int n = sc.nextInt();
            long k = sc.nextLong();
            long l = sc.nextLong();

            long[] s = new long[n];

            for (int i = 0; i < n; i++) {
                s[i] = sc.nextLong();
            }

            long friendSpeed = s[n - 1];

            long maxOther = 0;

            for (int i = 0; i < n - 1; i++) {
                maxOther = Math.max(maxOther, s[i]);
            }

            long bestSpeed = friendSpeed;

            if (k > 0) {
                bestSpeed += (l - 1) * k;
            }

            if (bestSpeed > maxOther) {
                System.out.println("Yes");
            } else {
                System.out.println("No");
            }
        }
    }
}

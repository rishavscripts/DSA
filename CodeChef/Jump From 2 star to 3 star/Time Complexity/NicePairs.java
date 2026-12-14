import java.util.Scanner;

public class NicePairs {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int t = sc.nextInt();

        while (t-- > 0) {

            int n = sc.nextInt();
            String s = sc.next();

            long count = 0;

            for (int i = 0; i < n; i++) {

                int d1 = s.charAt(i) - '0';

                for (int j = i + 1; j < n && j <= i + 9; j++) {

                    int d2 = s.charAt(j) - '0';

                    if ((j - i) == Math.abs(d2 - d1)) {
                        count++;
                    }
                }
            }

            System.out.println(count);
        }
    }
}

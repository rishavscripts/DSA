import java.util.Scanner;

public class ChefAndKeyBoard {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int t = sc.nextInt();

        while (t-- > 0) {

            long n = sc.nextLong();
            long m = sc.nextLong();
            long c = sc.nextLong();

            long count = 0;

            for (long d = 1; d * d <= c; d++) {

                if (c % d == 0) {

                    long x = d;
                    long y = c / d;

                    if (x <= n && y <= m) {
                        count++;
                    }

                    if (x != y) {

                        if (y <= n && x <= m) {
                            count++;
                        }
                    }
                }
            }

            System.out.println(count);
        }
    }
}

import java.util.Scanner;

public class SumProductSegments {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int t = sc.nextInt();

        while (t-- > 0) {

            long x = sc.nextLong();
            long y = sc.nextLong();

            long l1 = x / 2;
            long r1 = x - l1;

            long l2 = 1;
            long r2 = y;

            for (long i = 1; i <= y / i; i++) {

                if (y % i == 0) {
                    l2 = i;
                    r2 = y / i;
                }
            }

            if (r1 < l2 || r2 < l1) {

                System.out.println(l1 + " " + r1);
                System.out.println(l2 + " " + r2);

            } else {
                System.out.println(-1);
            }
        }
    }

}

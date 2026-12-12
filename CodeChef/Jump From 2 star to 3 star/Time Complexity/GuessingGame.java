import java.util.*;
public class GuessingGame {
    static Scanner sc = new Scanner(System.in);

    static long gcd(long a, long b) {
        while (b != 0) {
            long temp = a % b;
            a = b;
            b = temp;
        }
        return a;
    }

    public static void main(String[] args) {

        int t = sc.nextInt();

        while (t-- > 0) {

            long n = sc.nextLong();
            long m = sc.nextLong();

            long oddN = (n + 1) / 2;
            long evenN = n / 2;

            long oddM = (m + 1) / 2;
            long evenM = m / 2;

            long numerator =
                    oddN * evenM +
                    evenN * oddM;

            long denominator = n * m;

            long g = gcd(numerator, denominator);

            System.out.println(
                    (numerator / g) + "/" + (denominator / g)
            );
        }
    }
}

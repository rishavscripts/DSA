import java.util.*;
public class MinimumNumberOfPizzas {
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
            long k = sc.nextLong();

            long g = gcd(n, k);

            System.out.println(n / g);
        }
    }
}

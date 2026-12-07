import java.util.*;
public class ChefAndGCD {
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

            long x = sc.nextLong();
            long y = sc.nextLong();

            if (gcd(x, y) > 1) {
                System.out.println(0);
            } else if (gcd(x + 1, y) > 1 || gcd(x, y + 1) > 1) {
                System.out.println(1);
            } else {
                System.out.println(2);
            }
        }
    }
}

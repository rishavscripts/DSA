import java.util.Scanner;

public class AppyAndContest {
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
            long a = sc.nextLong();
            long b = sc.nextLong();
            long k = sc.nextLong();

            long lcm = (a / gcd(a, b)) * b;

            long solved =
                    (n / a) +
                    (n / b) -
                    2L * (n / lcm);

            if (solved >= k) {
                System.out.println("Win");
            } else {
                System.out.println("Lose");
            }
        }
    }
}

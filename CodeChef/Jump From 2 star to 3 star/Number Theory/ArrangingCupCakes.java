import java.util.Scanner;

public class ArrangingCupCakes {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int t = sc.nextInt();

        while (t-- > 0) {

            long n = sc.nextLong();

            long d = (long)Math.sqrt(n);

            while (n % d != 0) {
                d--;
            }

            System.out.println(n / d - d);
        }
    }
}

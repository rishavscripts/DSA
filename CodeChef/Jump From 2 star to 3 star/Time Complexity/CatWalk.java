import java.util.Scanner;

public class CatWalk {
    static Scanner sc = new Scanner(System.in);

    static boolean isPowerOfTwo(long x) {
        return x > 0 && (x & (x - 1)) == 0;
    }

    public static void main(String[] args) {

        int t = sc.nextInt();

        while (t-- > 0) {

            long n = sc.nextLong();

            while (n % 10 == 0) {
                n /= 10;
            }

            if (isPowerOfTwo(n)) {
                System.out.println("Yes");
            } else {
                System.out.println("No");
            }
        }
    }
}

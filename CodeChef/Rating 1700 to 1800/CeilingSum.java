import java.util.Scanner;

public class CeilingSum {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int t = sc.nextInt();

        while (t-- > 0) {

            long a = sc.nextLong();
            long b = sc.nextLong();

            long d = b - a;
            long ans;

            if (d == 0) {
                ans = 0;
            } else if (d % 2 == 0) {
                ans = d / 2 + 1;
            } else {
                ans = (d + 1) / 2;
            }

            System.out.println(ans);
        }
    }
}

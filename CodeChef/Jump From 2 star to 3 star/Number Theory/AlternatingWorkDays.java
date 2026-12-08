import java.util.Scanner;

public class AlternatingWorkDays {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int t = sc.nextInt();

        while (t-- > 0) {

            long A = sc.nextLong();
            long B = sc.nextLong();
            long P = sc.nextLong();
            long Q = sc.nextLong();

            if (P % A != 0 || Q % B != 0) {
                System.out.println("NO");
                continue;
            }

            long aliceWorks = P / A;
            long bobWorks = Q / B;

            if (Math.abs(aliceWorks - bobWorks) <= 1) {
                System.out.println("YES");
            } else {
                System.out.println("NO");
            }
        }
    }
}

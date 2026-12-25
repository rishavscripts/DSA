import java.util.Scanner;

public class ORTuples {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int t = sc.nextInt();

        while (t-- > 0) {

            int p = sc.nextInt();
            int q = sc.nextInt();
            int r = sc.nextInt();

            long ans = 1;

            for (int i = 0; i < 20; i++) {

                int a = (p >> i) & 1;
                int b = (q >> i) & 1;
                int c = (r >> i) & 1;

                int sum = a + b + c;

                if (sum == 1) {
                    ans = 0;
                    break;
                }

                if (sum == 3) {
                    ans *= 4;
                }
            }

            System.out.println(ans);
        }
    }
}

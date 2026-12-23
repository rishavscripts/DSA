import java.util.Scanner;

public class AverageGift {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int t = sc.nextInt();

        while (t-- > 0) {

            int n = sc.nextInt();
            int x = sc.nextInt();

            int min = Integer.MAX_VALUE;
            int max = Integer.MIN_VALUE;

            for (int i = 0; i < n; i++) {

                int num = sc.nextInt();

                min = Math.min(min, num);
                max = Math.max(max, num);
            }

            if (x >= min && x <= max) {
                System.out.println("YES");
            } else {
                System.out.println("NO");
            }
        }
    }
}

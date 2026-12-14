import java.util.Scanner;

public class TheNightsWatch {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int t = sc.nextInt();

        while (t-- > 0) {

            int n = sc.nextInt();
            char[] s = sc.next().toCharArray();

            int count = 0;

            for (int i = 0; i < n; i++) {

                if (s[i] == '1')
                    continue;

                boolean leftEmpty =
                        (i == 0 || s[i - 1] == '0');

                boolean rightEmpty =
                        (i == n - 1 || s[i + 1] == '0');

                if (leftEmpty && rightEmpty) {
                    s[i] = '1';
                    count++;
                }
            }

            System.out.println(count);
        }
    }
}

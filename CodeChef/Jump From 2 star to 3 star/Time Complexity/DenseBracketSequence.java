import java.util.Scanner;

public class DenseBracketSequence {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int t = sc.nextInt();

        while (t-- > 0) {

            int n = sc.nextInt();
            String s = sc.next();

            int open = 0;
            int close = 0;

            for (int i = 0; i < n; i++) {
                if (s.charAt(i) == ')') {
                    close++;
                }
            }

            int maxPairs = 0;

            for (int i = 0; i < n; i++) {

                if (s.charAt(i) == '(') {
                    open++;
                } else {
                    close--;
                }

                maxPairs = Math.max(maxPairs,
                                    Math.min(open, close));
            }

            System.out.println(n - 2 * maxPairs);
        }
    }
}

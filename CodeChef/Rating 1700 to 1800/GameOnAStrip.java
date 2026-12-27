import java.util.Scanner;

public class GameOnAStrip {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int t = sc.nextInt();

        while (t-- > 0) {

            int n = sc.nextInt();

            int maxLen = 0;
            int secondMax = 0;
            int count = 0;

            for (int i = 0; i < n; i++) {

                int x = sc.nextInt();

                if (x == 0) {
                    count++;
                } else {

                    if (count > maxLen) {
                        secondMax = maxLen;
                        maxLen = count;
                    } else if (count > secondMax) {
                        secondMax = count;
                    }

                    count = 0;
                }
            }

            if (count > maxLen) {
                secondMax = maxLen;
                maxLen = count;
            } else if (count > secondMax) {
                secondMax = count;
            }

            if (maxLen % 2 == 1 && maxLen > 2 * secondMax) {
                System.out.println("Yes");
            } else {
                System.out.println("No");
            }
        }
    }
}

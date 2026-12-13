import java.util.Scanner;

public class SleepyChef {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int t = sc.nextInt();

        while (t-- > 0) {

            int n = sc.nextInt();
            int k = sc.nextInt();

            String s = sc.next();

            long naps = 0;
            int count = 0;

            for (int i = 0; i < n; i++) {

                if (s.charAt(i) == '0') {
                    count++;
                } else {
                    naps += count / k;
                    count = 0;
                }
            }

            naps += count / k;

            System.out.println(naps);
        }
    }
}

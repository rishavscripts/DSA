import java.util.Scanner;

public class XOREngine {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int t = sc.nextInt();

        while (t-- > 0) {

            int n = sc.nextInt();
            int q = sc.nextInt();

            int even = 0;
            int odd = 0;

            for (int i = 0; i < n; i++) {

                int x = sc.nextInt();

                if (Integer.bitCount(x) % 2 == 0) {
                    even++;
                } else {
                    odd++;
                }
            }

            while (q-- > 0) {

                int p = sc.nextInt();

                if (Integer.bitCount(p) % 2 == 0) {
                    System.out.println(even + " " + odd);
                } else {
                    System.out.println(odd + " " + even);
                }
            }
        }
    }
}

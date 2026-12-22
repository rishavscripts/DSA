import java.util.*;
public class ChefAndFootballMatch {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int t = sc.nextInt();

        while (t-- > 0) {

            int n = sc.nextInt();

            long prevA = 0, prevB = 0;

            boolean canAB = true;
            boolean canBA = true;

            while (n-- > 0) {

                int type = sc.nextInt();
                long a = sc.nextLong();
                long b = sc.nextLong();

                if (type == 1) {

                    System.out.println("YES");

                    canAB = true;
                    canBA = false;

                } else {

                    boolean first =
                        (canAB && a >= prevA && b >= prevB) ||
                        (canBA && a >= prevB && b >= prevA);

                    boolean second =
                        (canAB && b >= prevA && a >= prevB) ||
                        (canBA && b >= prevB && a >= prevA);

                    if (a == b || first != second) {
                        System.out.println("YES");
                    } else {
                        System.out.println("NO");
                    }

                    canAB = first;
                    canBA = second;
                }

                prevA = a;
                prevB = b;
            }
        }
    }    
}

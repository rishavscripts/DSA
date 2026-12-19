import java.util.Scanner;

public class PolygonRelationship {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int t = sc.nextInt();

        while (t-- > 0) {

            int n = sc.nextInt();

            // Coordinates are not needed
            for (int i = 0; i < n; i++) {
                sc.nextLong();
                sc.nextLong();
            }

            long ans = 0;

            while (n >= 3) {
                ans += n;
                n /= 2;
            }

            System.out.println(ans);
        }
    }
}

import java.util.Scanner;

public class MaxEdges {
    static Scanner sc = new Scanner(System.in);

    public static void main (String[] args) throws java.lang.Exception
    {
        if (sc.hasNextInt()) {
            int t = sc.nextInt();
            while (t-- > 0) {
                long n = sc.nextLong();
                long k = sc.nextLong();
                long l = sc.nextLong();

                // If K + L > N, some vertices are both sources and sinks (isolated vertices)
                if (k + l > n) {
                    long common = k + l - n;
                    n -= common;
                    k -= common;
                    l -= common;
                }

                // Calculate maximum edges using the formula
                long middleVertices = n - k - l;
                long ans = (k * (n - k)) + (middleVertices * l) + (middleVertices * (middleVertices - 1) / 2);

                System.out.println(ans);
            }
        }
    }
}

import java.util.Scanner;

public class XORORED {
    
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int t = sc.nextInt();

        while (t-- > 0) {

            int n = sc.nextInt();

            long andVal = -1L;
            long orVal = 0;

            for (int i = 0; i < n; i++) {

                long x = sc.nextLong();

                if (i == 0) {
                    andVal = x;
                } else {
                    andVal &= x;
                }

                orVal |= x;
            }

            long X = andVal;
            long minOR = orVal ^ andVal;

            System.out.println(X + " " + minOR);
        }
    }
}

import java.util.Scanner;

public class ChefAndLinearChess {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int t = sc.nextInt();

        while (t-- > 0) {

            int n = sc.nextInt();
            long k = sc.nextLong();

            long answer = -1;
            long bestMoves = Long.MAX_VALUE;

            for (int i = 0; i < n; i++) {

                long p = sc.nextLong();

                if (p < k && (k - p) % p == 0) {

                    long moves = (k - p) / p;

                    if (moves < bestMoves) {
                        bestMoves = moves;
                        answer = p;
                    }
                }
            }

            System.out.println(answer);
        }
    }
}

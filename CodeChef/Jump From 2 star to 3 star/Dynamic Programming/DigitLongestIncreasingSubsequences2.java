import java.util.*;
public class DigitLongestIncreasingSubsequences2{
static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int t = sc.nextInt();

        while (t-- > 0) {

            int n = sc.nextInt();

            StringBuilder ans = new StringBuilder();

            for (int i = 0; i < n; i++) {
                int lis = sc.nextInt();
                ans.append(9 - lis);
            }

            System.out.println(ans);
        }
    }
}
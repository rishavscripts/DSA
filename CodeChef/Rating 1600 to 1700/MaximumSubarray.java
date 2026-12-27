import java.util.ArrayList;
import java.util.Scanner;

public class MaximumSubarray {
    static Scanner sc = new Scanner(System.in);

    public static long maxSubArraySum(ArrayList<Long> a) {
        long maxTot = Long.MIN_VALUE;
        long currentSum = 0;

        for (long val : a) {
            currentSum += val;
            if (maxTot < currentSum) {
                maxTot = currentSum;
            }
            if (currentSum < 0) {
                currentSum = 0;
            }
        }
        return maxTot;
    }

    public static void main (String[] args) throws java.lang.Exception
    {
        if (!sc.hasNextInt()) return;
        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            ArrayList<Long> a = new ArrayList<>();
            
            for (int i = 0; i < n; i++) {
                a.add(sc.nextLong());
            }

            int m = sc.nextInt();
            long positiveSumFromB = 0;

            for (int i = 0; i < m; i++) {
                long x = sc.nextLong();
                if (x > 0) {
                    positiveSumFromB += x;
                }
            }

            // Consider the case where we take the max subarray of A as is
            long maxAns = maxSubArraySum(a);

            // Case 1: Insert all positive elements of B at the beginning of A
            a.add(0, positiveSumFromB);
            maxAns = Math.max(maxAns, maxSubArraySum(a));
            a.remove(0); // restore

            // Case 2: Insert all positive elements of B at the end of A
            a.add(positiveSumFromB);
            maxAns = Math.max(maxAns, maxSubArraySum(a));
            a.remove(a.size() - 1); // restore

            System.out.println(maxAns);
        }
    }
}

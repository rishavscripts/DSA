import java.util.Scanner;

public class SurviveInChocoLand {
    static Scanner sc = new Scanner(System.in);

    public static void main (String[] args) throws java.lang.Exception
    {
        if (!sc.hasNextInt()) return;
        int t = sc.nextInt();
        
        while (t-- > 0) {
            int n = sc.nextInt(); // chocolates in a box
            int k = sc.nextInt(); // chocolates needed per day
            int s = sc.nextInt(); // total days to survive
            
            // Total Sundays in S days
            int sundays = s / 7;
            int buyingDays = s - sundays;
            
            // Check if total chocolates needed is greater than total chocolates you can buy
            // Or if you cannot survive the first week (specifically the first Sunday)
            if ((k * s) > (n * buyingDays) || (s >= 7 && (n - k) * 6 < k)) {
                System.out.println("-1");
            } else {
                // Minimum days to buy = ceil((k * s) / n)
                int totalChocolatesNeeded = k * s;
                int ans = (totalChocolatesNeeded + n - 1) / n;
                System.out.println(ans);
            }
        }
        sc.close();
    }
}

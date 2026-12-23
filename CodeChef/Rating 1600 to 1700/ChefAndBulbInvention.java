import java.util.Scanner;

public class ChefAndBulbInvention {
    static Scanner sc = new Scanner(System.in);

    public static void main (String[] args) throws java.lang.Exception
    {
        if (!sc.hasNextInt()) return;
        int t = sc.nextInt();
        
        StringBuilder sb = new StringBuilder();
        
        while (t-- > 0) {
            long n = sc.nextLong();
            long p = sc.nextLong();
            long k = sc.nextLong();
            
            long rem = n % k;
            long pMod = p % k;
            
            long ans = 0;
            long countPerGroup = n / k;
            
            // Elements in groups before pMod
            if (pMod < rem) {
                ans += pMod * (countPerGroup + 1);
            } else {
                ans += rem * (countPerGroup + 1) + (pMod - rem) * countPerGroup;
            }
            
            // Add the position of p within its own group (1-based index)
            ans += (p / k) + 1;
            
            sb.append(ans).append("\n");
        }
        
        System.out.print(sb);
    }
}

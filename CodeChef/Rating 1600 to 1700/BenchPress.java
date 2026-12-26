import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class BenchPress {
    static Scanner sc = new Scanner(System.in);

    public static void main (String[] args) throws java.lang.Exception
    {
        if (!sc.hasNextInt()) return;
        int t = sc.nextInt();
        
        StringBuilder out = new StringBuilder();
        
        while (t-- > 0) {
            int n = sc.nextInt();
            long w = sc.nextLong();
            long wr = sc.nextLong();
            
            Map<Long, Integer> freqMap = new HashMap<>();
            
            for (int i = 0; i < n; i++) {
                long weight = sc.nextLong();
                freqMap.put(weight, freqMap.getOrDefault(weight, 0) + 1);
            }
            
            long totalWeight = wr;
            
            // Add weights that can be symmetrically placed
            for (Map.Entry<Long, Integer> entry : freqMap.entrySet()) {
                long weightVal = entry.getKey();
                int count = entry.getValue();
                
                // We can only use an even number of identical weights for balance
                int usableCount = count - (count % 2);
                totalWeight += usableCount * weightVal;
            }
            
            if (totalWeight >= w) {
                out.append("YES\n");
            } else {
                out.append("NO\n");
            }
        }
        
        System.out.print(out);
    }
}

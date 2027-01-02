import java.util.Scanner;

public class MaxOut {
    static Scanner sc = new Scanner(System.in);

    public static void main (String[] args) throws java.lang.Exception
    {
        if (!sc.hasNextInt()) return;
        int t = sc.nextInt();
        
        while (t-- > 0) {
            int n = sc.nextInt();
            int[] a = new int[n];
            
            for (int i = 0; i < n; i++) {
                a[i] = sc.nextInt();
            }
            
            int maxMod = 0;
            
            // Checking all pairs to find the maximum A[i] % A[j]
            // Note: To avoid TLE on large N, sorting and using unique elements is ideal,
            // but here is the direct implementation using the static Scanner.
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    if (a[j] != 0) {
                        int rem = a[i] % a[j];
                        if (rem > maxMod) {
                            maxMod = rem;
                        }
                    }
                }
            }
            
            System.out.println(maxMod);
        }
    }
}

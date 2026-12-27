import java.util.Scanner;

public class DifferentString {
    static Scanner sc = new Scanner(System.in);

    public static void main (String[] args) throws java.lang.Exception
    {
        if (!sc.hasNextInt()) return;
        int t = sc.nextInt();
        
        while (t-- > 0) {
            int n = sc.nextInt();
            String[] s = new String[n];
            
            for (int i = 0; i < n; i++) {
                s[i] = sc.next();
            }
            
            StringBuilder ans = new StringBuilder();
            
            // Construct the answer using the diagonal elements
            for (int i = 0; i < n; i++) {
                char currentChar = s[i].charAt(i);
                if (currentChar == '0') {
                    ans.append('1');
                } else {
                    ans.append('0');
                }
            }
            
            System.out.println(ans.toString());
        }
        
        sc.close();
    }
}

import java.util.Scanner;

public class ChefAndTheHiringEvent {
    static Scanner sc = new Scanner(System.in);

    public static void main (String[] args) throws java.lang.Exception
    {
        if (!sc.hasNextInt()) return;
        int t = sc.nextInt();
        
        StringBuilder output = new StringBuilder();
        
        while (t-- > 0) {
            long k = sc.nextLong();
            // The 1st magical number is 0, so we use (k - 1)
            long n = k - 1;
            
            if (n == 0) {
                output.append("0\n");
                continue;
            }
            
            StringBuilder base5 = new StringBuilder();
            while (n > 0) {
                long rem = n % 5;
                // Multiply the base 5 digit by 2 to get the magical digit
                base5.append(rem * 2);
                n /= 5;
            }
            
            // Reverse to get the correct order of digits and append to output
            output.append(base5.reverse().toString()).append("\n");
        }
        
        System.out.print(output);
    }
}

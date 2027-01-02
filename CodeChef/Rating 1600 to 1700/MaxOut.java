import java.util.Scanner;

public class MaxOut {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();

            int largest = Integer.MIN_VALUE;
            int secondLargest = Integer.MIN_VALUE;

            for (int i = 0; i < n; i++) {
                int x = sc.nextInt();

                if (x > largest) {
                    secondLargest = largest;
                    largest = x;
                } 
                else if (x < largest && x > secondLargest) {
                    secondLargest = x;
                }
            }

            System.out.println(
                secondLargest == Integer.MIN_VALUE ? 0 : secondLargest
            );
        }

        sc.close();
    }
}

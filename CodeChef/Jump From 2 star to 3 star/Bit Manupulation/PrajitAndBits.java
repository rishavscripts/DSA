import java.util.*;
public class PrajitAndBits {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int t = sc.nextInt();

        while (t-- > 0) {

            long n = sc.nextLong();

            int totalBits = Long.toBinaryString(n).length();
            int setBits = Long.bitCount(n);

            System.out.println(totalBits - setBits);
        }
    }
}

import java.util.*;
public class ChefAndChefina {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int t = sc.nextInt();

        while (t-- > 0) {

            long x = sc.nextLong();
            long y = sc.nextLong();

            System.out.println(x ^ y);
        }
    }
}

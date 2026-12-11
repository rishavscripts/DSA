import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Scanner;

public class YetAnotherCuteGirl {
    static  Scanner sc = new Scanner(System.in);
    static ArrayList<Long> special = new ArrayList<>();

    static void sieve(boolean[] prime) {

        Arrays.fill(prime, true);
        prime[0] = prime[1] = false;

        for (int i = 2; i * i < prime.length; i++) {
            if (prime[i]) {
                for (int j = i * i; j < prime.length; j += i) {
                    prime[j] = false;
                }
            }
        }
    }

    static long power(long a, int b, long limit) {

        long result = 1;

        while (b-- > 0) {

            if (result > limit / a) {
                return limit + 1;
            }

            result *= a;
        }

        return result;
    }

    static int lowerBound(ArrayList<Long> arr, long x) {

        int l = 0, r = arr.size();

        while (l < r) {

            int mid = (l + r) / 2;

            if (arr.get(mid) >= x) r = mid;
            else l = mid + 1;
        }

        return l;
    }

    static int upperBound(ArrayList<Long> arr, long x) {

        int l = 0, r = arr.size();

        while (l < r) {

            int mid = (l + r) / 2;

            if (arr.get(mid) > x) r = mid;
            else l = mid + 1;
        }

        return l;
    }

    public static void main(String[] args) {

        boolean[] prime = new boolean[1000001];
        sieve(prime);

        ArrayList<Integer> primes = new ArrayList<>();

        for (int i = 2; i <= 1000000; i++) {
            if (prime[i]) primes.add(i);
        }

        HashSet<Long> set = new HashSet<>();

        long LIMIT = 1000000000000L;

        for (int p : primes) {

            for (int q : primes) {

                int exp = q - 1;

                long val = power(p, exp, LIMIT);

                if (val > LIMIT) break;

                set.add(val);
            }
        }

        special.addAll(set);
        Collections.sort(special);

       

        int T = sc.nextInt();

        while (T-- > 0) {

            long L = sc.nextLong();
            long R = sc.nextLong();

            int ans = upperBound(special, R)
                    - lowerBound(special, L);

            System.out.println(ans);
        }
    }
}

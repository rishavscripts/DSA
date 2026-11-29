import java.util.*;
public class JonAndSelina {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int t = sc.nextInt();

        while (t-- > 0) {

            String s = sc.next();

            int[] freq = new int[26];

            for (int i = 0; i < s.length(); i++) {
                freq[s.charAt(i) - 'a']++;
            }

            char ans = '#';

            for (int i = 0; i < 26; i++) {
                if (freq[i] % 2 == 1) {
                    ans = (char) ('a' + i);
                    break;
                }
            }

            if (ans == '#') {
                System.out.println(-1);
            } else {
                System.out.println(ans);
            }
        }
    }
}

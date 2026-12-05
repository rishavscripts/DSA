import java.util.ArrayList;
import java.util.Scanner;

public class WString {
    static Scanner sc = new Scanner(System.in);

    static int maxFrequency(int[][] prefix, int left, int right) {

        if (left > right) {
            return 0;
        }

        int max = 0;

        for (int ch = 0; ch < 26; ch++) {
            int freq = prefix[ch][right + 1] - prefix[ch][left];
            max = Math.max(max, freq);
        }

        return max;
    }

    public static void main(String[] args) {

        int t = sc.nextInt();

        while (t-- > 0) {

            String s = sc.next();
            int n = s.length();

            int[][] prefix = new int[26][n + 1];
            ArrayList<Integer> hashes = new ArrayList<>();

            for (int i = 0; i < n; i++) {

                for (int j = 0; j < 26; j++) {
                    prefix[j][i + 1] = prefix[j][i];
                }

                char ch = s.charAt(i);

                if (ch == '#') {
                    hashes.add(i);
                } else {
                    prefix[ch - 'a'][i + 1]++;
                }
            }

            int answer = 0;

            for (int i = 0; i + 2 < hashes.size(); i++) {

                int p1 = hashes.get(i);
                int p2 = hashes.get(i + 1);
                int p3 = hashes.get(i + 2);

                int part1 = maxFrequency(prefix, 0, p1 - 1);
                int part2 = maxFrequency(prefix, p1 + 1, p2 - 1);
                int part3 = maxFrequency(prefix, p2 + 1, p3 - 1);
                int part4 = maxFrequency(prefix, p3 + 1, n - 1);

                if (part1 > 0 && part2 > 0 && part3 > 0 && part4 > 0) {

                    answer = Math.max(
                            answer,
                            part1 + part2 + part3 + part4 + 3
                    );
                }
            }

            System.out.println(answer);
        }
    }
}

import java.util.*;
public class ChefAndFrogs{
static Scanner sc = new Scanner(System.in);

    static class Frog {
        int pos;
        int idx;

        Frog(int pos, int idx) {
            this.pos = pos;
            this.idx = idx;
        }
    }

    public static void main(String[] args) {

        int n = sc.nextInt();
        int k = sc.nextInt();
        int p = sc.nextInt();

        Frog[] frogs = new Frog[n];

        for (int i = 0; i < n; i++) {
            frogs[i] = new Frog(sc.nextInt(), i);
        }

        Arrays.sort(frogs, (a, b) -> Integer.compare(a.pos, b.pos));

        int[] group = new int[n];

        int g = 0;
        group[frogs[0].idx] = g;

        for (int i = 1; i < n; i++) {

            if ((long) frogs[i].pos - frogs[i - 1].pos > k) {
                g++;
            }

            group[frogs[i].idx] = g;
        }

        StringBuilder sb = new StringBuilder();

        while (p-- > 0) {

            int a = sc.nextInt() - 1;
            int b = sc.nextInt() - 1;

            if (group[a] == group[b]) {
                sb.append("Yes\n");
            } else {
                sb.append("No\n");
            }
        }

        System.out.print(sb);
    }
}
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashSet;
import java.util.Set;
import java.util.StringTokenizer;

public class Main {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer st;
    static int N, M;
    static int[] trains;

    public static void main(String[] args) throws IOException {
        readInput();
        getAnswer();
    }

    private static void getAnswer() throws IOException {
        while (M-- > 0) {
            int op = init();
            int train = init();
            int idx = st.hasMoreTokens() ? init() - 1 : 0;

            if (op == 1) trains[train] |= (1 << idx);
            else if (op == 2) trains[train] &= ~(1 << idx);
            else if (op == 3) trains[train] = (trains[train] << 1) & ~(1 << 20);
            else if (op == 4) trains[train] >>= 1;
        }

        Set<Integer> pass = new HashSet<>();
        for (int i = 1; i <= N; i++) {
            pass.add(trains[i]);
        }
        System.out.print(pass.size());
    }

    private static void readInput() throws IOException {
        N = init();
        M = init();
        trains = new int[N + 1];
    }

    static int init() throws IOException {
        if (st == null || !st.hasMoreTokens()) {
            st = new StringTokenizer(br.readLine());
        }
        return Integer.parseInt(st.nextToken());
    }
}
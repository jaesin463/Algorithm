import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer st;
    static final int MAX_LOG = 19;
    static int m, Q;
    static int[][] f;

    public static void main(String[] args) throws IOException {
        readInput();
        getAnswer();
    }

    private static void getAnswer() throws IOException {
        StringBuilder sb = new StringBuilder();
        prepare();
        while (Q-- > 0) {
            int n = init();
            int x = init();

            for (int i = 0; i < MAX_LOG + 1; i++) {
                if ((n & (1 << i)) != 0)
                    x = f[i][x];
            }
            sb.append(x).append("\n");
        }
        System.out.print(sb);
    }

    static void prepare() {
        for (int i = 1; i < MAX_LOG + 1; i++) {
            for (int j = 1; j < m + 1; j++) {
                f[i][j] = f[i - 1][f[i - 1][j]];
            }
        }
    }

    private static void readInput() throws IOException {
        m = init();
        f = new int[MAX_LOG + 1][m + 1];
        for (int i = 1; i < m + 1; i++) {
            f[0][i] = init();
        }
        Q = init();
    }

    static int init() throws IOException {
        if (st == null || !st.hasMoreTokens()) {
            st = new StringTokenizer(br.readLine());
        }
        return Integer.parseInt(st.nextToken());
    }
}

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

class Main {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer st;
    static int N;

    static void solve() {
        StringBuilder sb = new StringBuilder();
        int[] queen = new int[N + 1];
        queen[1] = N >> 1;
        sb.append(queen[1]).append("\n");
        for (int row = 2; row < N + 1; row++) {
            queen[row] = queen[row - 1] + queen[1];
            if (queen[row] > N) queen[row] = queen[row] - N - (N % 2 == 1 ? 0 : 1);
            sb.append(queen[row]).append("\n");
        }
        System.out.print(sb);
    }

    public static void main(String[] args) throws IOException {
        make();
        solve();
    }

    static void make() throws IOException {
        N = init();
    }

    static int init() throws IOException {
        return Integer.parseInt(br.readLine());
    }

    static int init(StringTokenizer st) {
        return Integer.parseInt(st.nextToken());
    }
}
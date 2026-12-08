import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
    private static final BufferedReader br = new BufferedReader((new InputStreamReader(System.in)));
    private static int N, M;
    private static int[][] board;
    private static long ans = -1;

    public static void main(String[] args) throws IOException {
        make();
        solve();
    }

    private static void make() throws IOException {
        StringTokenizer st = new StringTokenizer(br.readLine().trim());
        N = init(st);
        M = init(st);

        board = new int[N][M];

        for (int i = 0; i < N; i++) {
            char[] c = br.readLine().toCharArray();
            for (int j = 0; j < M; j++) {
                board[i][j] = c[j] - '0';
            }
        }
    }

    static private void solve() {
        for (int r = 0; r < N; r++) {
            for (int c = 0; c < M; c++) {
                checkSquare(board[r][c]);
                searchFrom(r, c);
            }
        }
        System.out.print(ans);
    }

    static void searchFrom(int r, int c) {
        for (int dr = -N + 1; dr < N; dr++) {
            for (int dc = -M + 1; dc < M; dc++) {
                if (dr == 0 && dc == 0) continue;
                trace(r, c, dr, dc);
            }
        }
    }

    static void trace(int r, int c, int dr, int dc) {
        long num = 0;
        while (r >= 0 && r < N && c >= 0 && c < M) {
            num = num * 10 + board[r][c];
            checkSquare(num);
            r += dr;
            c += dc;
        }
    }

    static void checkSquare(long num) {
        if (num <= ans) return;

        int last = (int) (num % 10);
        if (last == 2 || last == 3 || last == 7 || last == 8) return;
        long sqrt = (long) Math.sqrt(num);
        if (sqrt * sqrt == num) {
            ans = num;
        }
    }

    static int init(StringTokenizer st) throws IOException {
        return Integer.parseInt(st.nextToken());
    }

}

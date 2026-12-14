import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class Main {
    static final BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer st;
    static int N, M;
    static int[][] map, dp;

    public static void main(String[] args) throws IOException {
        readInput();
        maxSum();
    }

    private static void maxSum() {
        for (int c = 1; c < M + 1; c++) {
            dp[1][c] = dp[1][c - 1] + map[1][c];
        }

        int[] leftDp;
        int[] rightDp;

        for (int r = 2; r < N + 1; r++) {
            leftDp = new int[M + 1];
            rightDp = new int[M + 1];

            leftDp[1] = dp[r - 1][1] + map[r][1];
            for (int c = 2; c < M + 1; c++) {
                leftDp[c] = Math.max(dp[r - 1][c], leftDp[c - 1]) + map[r][c];
            }

            rightDp[M] = dp[r - 1][M] + map[r][M];
            for (int c = M - 1; c > 0; c--) {
                rightDp[c] = Math.max(dp[r - 1][c], rightDp[c + 1]) + map[r][c];
            }

            for (int c = 1; c < M + 1; c++) {
                dp[r][c] = Math.max(leftDp[c], rightDp[c]);
            }
        }
        System.out.print(dp[N][M]);
    }

    private static void readInput() throws IOException {
        st = new StringTokenizer(br.readLine().trim());
        N = init();
        M = init();

        map = new int[N + 1][M + 1];
        dp = new int[N + 1][M + 1];

        for (int r = 1; r < N + 1; r++) {
            st = new StringTokenizer(br.readLine().trim());

            for (int c = 1; c < M + 1; c++) {
                map[r][c] = init();
            }
        }
    }

    private static int init() throws IOException {
        if (st != null && st.hasMoreTokens())
            return Integer.parseInt(st.nextToken());
        return Integer.parseInt(br.readLine().trim());
    }
}
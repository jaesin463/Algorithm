import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class Main {
    static final BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer st;
    static int N;
    static int[] dp;

    public static void main(String[] args) throws IOException {
        readInput();
        getSquare();

    }

    private static void getSquare() {
        for (int x = 2; x <= N; x++) {
            int min = Integer.MAX_VALUE;
            for (int y = 1; y * y <= x; y++) {
                min = Math.min(min, dp[x - y * y]);
            }
            dp[x] = min + 1;
        }
        System.out.print(dp[N]);
    }

    private static void readInput() throws IOException {
        st = new StringTokenizer(br.readLine().trim());
        N = init();
        dp = new int[N + 1];
        dp[0] = 0;
        dp[1] = 1;
    }

    private static int init() throws IOException {
        if (st != null && st.hasMoreTokens())
            return Integer.parseInt(st.nextToken());
        return Integer.parseInt(br.readLine().trim());
    }
}
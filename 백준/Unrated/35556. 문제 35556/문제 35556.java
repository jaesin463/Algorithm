import java.io.*;
import java.util.*;

public class Main {
    static final long MOD = 998_244_353L;
    static int N, K;

    public static void main(String[] args) throws Exception {
        readInput();
        getAnswer();
    }

    private static void getAnswer() {
        long[] dp = new long[K + 1];
        dp[0] = (N == 0 && K == 0) ? 1L : 0L;

        for (int n = 1; n <= N; n++) {
            int maxK = Math.min(n, K);
            for (int k = maxK; k >= 1; k--) {
                if (n == k) {
                    dp[k] = 1L;
                } else {
                    dp[k] = (dp[k] * k + dp[k - 1]) % MOD;
                }
            }
        }

        System.out.print(dp[K] % MOD);
    }

    private static void readInput() throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken());
        K = Integer.parseInt(st.nextToken());
    }
}
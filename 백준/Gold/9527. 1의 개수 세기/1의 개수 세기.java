import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Main {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer st;
    static long A, B;
    static long[] dp = new long[56];

    public static void main(String[] args) throws IOException {
        readInput();
        getAnswer();
    }

    private static void getAnswer() {
        System.out.print(cntOnes(B) - cntOnes(A - 1));
    }

    private static long cntOnes(long n) {
        if (n <= 0) return 0;
        long sum = 0;
        while (n > 0) {
            int k = 63 - Long.numberOfLeadingZeros(n);
            long base = 1L << k;
            sum += dp[k] + (n - base + 1);
            n -= base;
        }
        return sum;
    }


    private static void readInput() throws IOException {
        A = init();
        B = init();

        int maxBit = 64 - Long.numberOfLeadingZeros(B);
        dp = new long[maxBit];

        dp[0] = 0;
        for (int i = 1; i < maxBit; i++) {
            dp[i] = (dp[i - 1] << 1) + (1L << (i - 1));
        }
    }

    static long init() throws IOException {
        if (st == null || !st.hasMoreTokens()) {
            st = new StringTokenizer(br.readLine());
        }
        return Long.parseLong(st.nextToken());
    }
}
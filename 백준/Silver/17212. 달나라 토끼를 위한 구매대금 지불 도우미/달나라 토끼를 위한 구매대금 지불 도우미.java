import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class Main {
    static final BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer st;
    static int cost;

    public static void main(String[] args) throws IOException {
        readInput();
        getAnswer();
    }

    private static void getAnswer() {
        if(cost <= 1) {
            System.out.print(cost);
            return;
        }

        int[] dp = new int[cost + 1];
        dp[0] = 0;
        dp[1] = dp[2] = 1;

        for (int i = 3; i < cost + 1; i++) {
            dp[i] = calculateCost(dp, i);
        }

        System.out.print(dp[cost]);
    }

    private static int calculateCost(int[] dp, int i) {
        int min = Math.min(dp[i - 2] + 1, dp[i - 1] + 1);
        if (i >= 5) {
            min = Math.min(min, dp[i - 5] + 1);
        }
        if (i >= 7) {
            min = Math.min(min, dp[i - 7] + 1);
        }
        return min;
    }

    private static void readInput() throws IOException {
        cost = init();
    }

    private static int init() throws IOException {
        if (st != null && st.hasMoreTokens())
            return Integer.parseInt(st.nextToken());
        return Integer.parseInt(br.readLine().trim());
    }
}
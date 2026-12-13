import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class Main {
    static final BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer st;
    static int N;
    static char[] chars;
    static boolean[][] isPal;


    public static void main(String[] args) throws IOException {
        readInput();
        palindrome();
        getMin();
    }

    static void getMin() {
        int[] dp = new int[N + 1];
        Arrays.fill(dp, Integer.MAX_VALUE);
        dp[0] = 0;

        for (int e = 1; e <= N; e++) {
            for (int s = 1; s <= e; s++) {
                if (isPal[s][e]) {
                    dp[e] = Math.min(dp[e], dp[s - 1] + 1);
                }
            }
        }

        System.out.print(dp[N]);
    }

    static void palindrome() {
        for (int i = 1; i <= N; i++) {
            isPal[i][i] = true;
        }

        for (int i = 1; i < N; i++) {
            if (chars[i] == chars[i + 1])
                isPal[i][i + 1] = true;
        }

        for (int len = 3; len <= N; len++) {
            for (int s = 1; s + len - 1 <= N; s++) {
                int e = s + len - 1;
                if (chars[s] == chars[e] && isPal[s + 1][e - 1])
                    isPal[s][e] = true;
            }
        }
    }

    private static void readInput() throws IOException {
        String str = br.readLine();
        N = str.length();
        chars = new char[N + 1];
        for (int i = 1; i <= N; i++) {
            chars[i] = str.charAt(i - 1);
        }
        isPal = new boolean[N + 1][N + 1];
    }

    private static int init() throws IOException {
        if (st != null && st.hasMoreTokens())
            return Integer.parseInt(st.nextToken());
        return Integer.parseInt(br.readLine().trim());
    }
}
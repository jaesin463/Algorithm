import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;

public class Main {
    static int N;
    static char[] chars;

    public static void main(String[] args) throws IOException {
        readInput();
        boolean[][] isPal = buildPalindromeTable();
        int answer = getMinPartitions(isPal);
        System.out.println(answer);
    }

    private static void readInput() throws IOException {
        try (BufferedReader br = new BufferedReader(new InputStreamReader(System.in))) {
            String str = br.readLine();
            N = str.length();
            chars = new char[N + 1];
            for (int i = 1; i <= N; i++) {
                chars[i] = str.charAt(i - 1);
            }
        }
    }

    private static boolean[][] buildPalindromeTable() {
        boolean[][] isPal = new boolean[N + 1][N + 1];

        for (int center = 1; center <= N; center++) {
            expandPalindrome(isPal, center, center);
            expandPalindrome(isPal, center, center + 1);
        }

        return isPal;
    }

    private static void expandPalindrome(boolean[][] isPal, int left, int right) {
        while (left >= 1 && right <= N && chars[left] == chars[right]) {
            isPal[left][right] = true;
            left--;
            right++;
        }
    }

    private static int getMinPartitions(boolean[][] isPal) {
        int[] dp = new int[N + 1];
        Arrays.fill(dp, Integer.MAX_VALUE);
        dp[0] = 0;

        for (int e = 1; e <= N; e++) {
            dp[e] = dp[e - 1] + 1;
            
            for (int s = 1; s < e; s++) {
                if (isPal[s][e]) {
                    dp[e] = Math.min(dp[e], dp[s - 1] + 1);
                }
            }
        }

        return dp[N];
    }
}

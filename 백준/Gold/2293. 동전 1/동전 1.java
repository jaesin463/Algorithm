import java.io.*;
import java.util.StringTokenizer;

public class Main {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer st;
    static int N, K, coin[];

    static void solution() throws IOException {
        int[] dp = new int[K + 1];
        dp[0] = 1;

        for (int i = 0; i < N; i++) {
            for (int j = 1; j <= K; j++) {
                if (j >= coin[i])
                    dp[j] += dp[j - coin[i]];
            }
        }

        System.out.println(dp[K]);
    }

    static void make() throws IOException {
        st = new StringTokenizer(br.readLine());

        N = init(st);
        K = init(st);
        coin = new int[N];

        for (int i = 0; i < N; i++) {
            coin[i] = init();
        }
    }

    public static void main(String[] args) throws IOException {
        make();
        solution();
    }

    static int init() throws IOException {
        return Integer.parseInt(br.readLine());
    }

    static int init(StringTokenizer st) throws IOException {
        return Integer.parseInt(st.nextToken());
    }

}
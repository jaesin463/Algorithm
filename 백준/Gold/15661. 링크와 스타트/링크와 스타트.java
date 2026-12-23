import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer st;
    static int N;
    static int[][] S;
    static int limit;

    public static void main(String[] args) throws IOException {
        readInput();
        getAnswer();
    }

    private static void getAnswer() {
        int min = Integer.MAX_VALUE;
        for (int i = 1; i < limit; i++) {
            int diff = getDiff(i);
            min = Math.min(min, diff);
        }
        System.out.print(min);
    }

    private static int getDiff(int teamStart) {
        int totalStart = 0, totalLink = 0;
        for (int i = 0; i < N - 1; i++) {
            boolean iStart = (teamStart & (1 << i)) != 0;
            for (int j = i + 1; j < N; j++) {
                boolean jStart = (teamStart & (1 << j)) != 0;
                if (iStart && jStart) {
                    totalStart += S[i][j] + S[j][i];
                } else if (!iStart && !jStart) {
                    totalLink += S[i][j] + S[j][i];
                }
            }
        }
        return Math.abs(totalStart - totalLink);
    }

    private static void readInput() throws IOException {
        N = init();
        limit = 1 << (N - 1);
        S = new int[N][N];
        for (int i = 0; i < N; i++)
            for (int j = 0; j < N; j++)
                S[i][j] = init();
    }

    static int init() throws IOException {
        if (st == null || !st.hasMoreTokens()) {
            st = new StringTokenizer(br.readLine());
        }
        return Integer.parseInt(st.nextToken());
    }
}
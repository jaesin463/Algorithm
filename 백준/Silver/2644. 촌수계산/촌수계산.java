import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class Main {
    static final BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer st;
    static int N, M;
    static int P1, P2;
    static int[][] dist;
    static final int MAX = Integer.MAX_VALUE >> 1;

    public static void main(String[] args) throws IOException {
        readInput();
        getAnswer();
    }

    private static void getAnswer() {
        for (int k = 1; k < N + 1; k++) {
            for (int i = 1; i < N + 1; i++) {
                for (int j = 1; j < N + 1; j++) {
                    dist[i][j] = Math.min(dist[i][j], dist[i][k] + dist[k][j]);
                }
            }
        }
        System.out.print(dist[P1][P2] != MAX ? dist[P1][P2] : -1);
    }

    private static void readInput() throws IOException {
        N = init();
        st = new StringTokenizer(br.readLine().trim());
        P1 = init();
        P2 = init();

        dist = new int[N + 1][N + 1];
        for (int i = 1; i < N + 1; i++) {
            Arrays.fill(dist[i], MAX);
            dist[i][i] = 0;
        }

        M = init();
        for (int i = 0; i < M; i++) {
            st = new StringTokenizer(br.readLine().trim());
            int a = init();
            int b = init();
            dist[a][b] = dist[b][a] = 1;
        }
    }

    private static int init() throws IOException {
        if (st != null && st.hasMoreTokens())
            return Integer.parseInt(st.nextToken());
        return Integer.parseInt(br.readLine().trim());
    }
}
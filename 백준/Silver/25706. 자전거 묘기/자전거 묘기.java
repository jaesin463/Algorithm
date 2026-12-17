import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class Main {
    static final BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer st;
    static int N;
    static int[] road;

    public static void main(String[] args) throws IOException {
        readInput();
        getAnswer();
    }

    private static void getAnswer() throws IOException {
        StringBuilder sb = new StringBuilder();
        int[] dist = new int[N];
        dist[N - 1] = 1;

        for (int i = N - 2; i >= 0; i--) {
            if (i + road[i] + 1 > N - 1)
                dist[i] = 1;
            else
                dist[i] = dist[i + road[i] + 1] + 1;
        }

        for (int i = 0; i < N; i++) {
            sb.append(dist[i]).append(' ');
        }

        System.out.print(sb.toString().trim());
    }

    private static void readInput() throws IOException {
        N = init();

        road = new int[N];
        st = new StringTokenizer(br.readLine().trim());
        for (int i = 0; i < N; i++) {
            road[i] = init();
        }
    }

    private static int init() throws IOException {
        if (st != null && st.hasMoreTokens())
            return Integer.parseInt(st.nextToken());
        return Integer.parseInt(br.readLine().trim());
    }
}
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class Main {
    static final BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer st;
    static int N, M;
    static List<Integer>[] graph;
    static final int MOD = 1_000_000_007;

    public static void main(String[] args) throws IOException {
        readInput();
        getAnswer();
    }

    private static void getAnswer() {
        int[] depthCnt = new int[N];
        calculateDepthCnt(depthCnt);

        long total = 1L;
        for (int i = 0; i < N; i++) {
            if (depthCnt[i] == 0) break;
            total = (total * (depthCnt[i] + 1)) % MOD;
        }

        total = (total - 1 + MOD) % MOD;
        System.out.print(total);
    }

    private static void calculateDepthCnt(int[] cnt) {
        Queue<Integer> q = new LinkedList<>();
        q.offer(1);

        int[] dist = new int[N + 1];
        Arrays.fill(dist, -1);
        dist[1] = 0;

        while (!q.isEmpty()) {
            int cur = q.poll();
            cnt[dist[cur]]++;

            for (int nxt : graph[cur]) {
                if (dist[nxt] == -1) {
                    dist[nxt] = dist[cur] + 1;
                    q.offer(nxt);
                }
            }
        }
    }

    private static void readInput() throws IOException {
        st = new StringTokenizer(br.readLine());
        N = init();
        M = init();


        graph = new ArrayList[N + 1];
        for (int i = 0; i < N + 1; i++) {
            graph[i] = new ArrayList<>();
        }

        for (int i = 0; i < M; i++) {
            st = new StringTokenizer(br.readLine().trim());
            int u = init();
            int v = init();

            graph[u].add(v);
            graph[v].add(u);
        }
    }

    private static int init() throws IOException {
        if (st != null && st.hasMoreTokens())
            return Integer.parseInt(st.nextToken());
        return Integer.parseInt(br.readLine().trim());
    }
}
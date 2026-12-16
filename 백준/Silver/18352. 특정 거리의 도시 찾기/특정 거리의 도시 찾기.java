import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class Main {
    static final BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static final StringBuilder sb = new StringBuilder();
    static StringTokenizer st;
    static int N, M, K, X;
    static final List<List<Integer>> graph = new ArrayList<>();
    static int[] dist;
    static final int INF = Integer.MAX_VALUE - 1;

    public static void main(String[] args) throws IOException {
        readInput();
        getAnswer();
    }

    // X에서 다른 모든 노드까지 최단 거리를 구하고,
    // 그 중 거리가 K인 도시의 번호
    // 없다면 -1
    private static void getAnswer() {
        Queue<Integer> q = new LinkedList<>();
        q.offer(X);

        while (!q.isEmpty()) {
            int from = q.poll();

            for (int i = 0; i < graph.get(from).size(); i++) {
                int to = graph.get(from).get(i);
                if (dist[to] > dist[from] + 1) {
                    dist[to] = dist[from] + 1;
                    q.offer(to);
                }
            }
        }

        for (int i = 1; i < N + 1; i++) {
            if (dist[i] == K)
                sb.append(i).append("\n");
        }

        System.out.print(sb.length() == 0 ? -1 : sb);
    }

    private static void readInput() throws IOException {
        st = new StringTokenizer(br.readLine());
        N = init();
        M = init();
        K = init();
        X = init();

        for (int i = 0; i < N + 1; i++) {
            graph.add(new ArrayList<>());
        }

        for (int i = 0; i < M; i++) {
            st = new StringTokenizer(br.readLine());
            int from = init();
            int to = init();
            graph.get(from).add(to);
        }

        dist = new int[N + 1];
        Arrays.fill(dist, INF);
        dist[X] = 0;
    }

    private static int init() throws IOException {
        if (st != null && st.hasMoreTokens())
            return Integer.parseInt(st.nextToken());
        return Integer.parseInt(br.readLine().trim());
    }
}
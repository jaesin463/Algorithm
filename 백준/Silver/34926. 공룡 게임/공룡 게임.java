import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class Main {
    static final BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer st;
    static int N, K;
    static char[] map;
    static boolean[] visited;

    public static void main(String[] args) throws IOException {
        readInput();
        getAnswer();
    }

    private static void getAnswer() {
        Queue<Integer> q = new LinkedList<>();
        q.offer(0);
        visited[0] = true;

        while (!q.isEmpty()) {
            int cur = q.poll();

            if (cur == N - 1) {
                System.out.print("YES");
                return;
            }

            // 이번 칸에서 걸어서 +1 칸에 가는 경우
            int next = cur + 1;
            if (!visited[next] && map[next] == '_') {
                visited[next] = true;
                q.offer(next);
            }
            // 이번 칸에서 뛰어서 +K 칸에 가는 경우
            // 점프했을 때, N칸 이상 벗어나면 안됨
            next = cur + K;
            if (next < N && !visited[next] && map[next] == '_') {
                visited[next] = true;
                q.offer(next);
            }
        }
        System.out.print("NO");
    }

    private static void readInput() throws IOException {
        st = new StringTokenizer(br.readLine().trim());
        N = init();
        K = init();

        map = br.readLine().toCharArray();
        visited = new boolean[N];
    }

    private static int init() throws IOException {
        if (st != null && st.hasMoreTokens())
            return Integer.parseInt(st.nextToken());
        return Integer.parseInt(br.readLine().trim());
    }
}
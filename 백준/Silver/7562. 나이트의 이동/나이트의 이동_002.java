import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.StringTokenizer;

public class Main {
    private static final int[] DX = {-2, -1, 1, 2, 2, 1, -1, -2};
    private static final int[] DY = {1, 2, 2, 1, -1, -2, -2, -1};

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();
        int t = Integer.parseInt(br.readLine().trim());

        while (t-- > 0) {
            int l = Integer.parseInt(br.readLine().trim());

            StringTokenizer st = new StringTokenizer(br.readLine());
            int sx = Integer.parseInt(st.nextToken());
            int sy = Integer.parseInt(st.nextToken());

            st = new StringTokenizer(br.readLine());
            int ex = Integer.parseInt(st.nextToken());
            int ey = Integer.parseInt(st.nextToken());

            sb.append(bfs(l, sx, sy, ex, ey)).append('\n');
        }

        System.out.print(sb);
    }

    private static int bfs(int l, int sx, int sy, int ex, int ey) {
        if (sx == ex && sy == ey) {
            return 0;
        }

        int[][] dist = new int[l][l];
        boolean[][] visited = new boolean[l][l];
        ArrayDeque<int[]> queue = new ArrayDeque<>();

        visited[sx][sy] = true;
        queue.add(new int[]{sx, sy});

        while (!queue.isEmpty()) {
            int[] cur = queue.poll();
            int x = cur[0];
            int y = cur[1];

            for (int d = 0; d < 8; d++) {
                int nx = x + DX[d];
                int ny = y + DY[d];

                if (nx < 0 || nx >= l || ny < 0 || ny >= l || visited[nx][ny]) {
                    continue;
                }
                if (nx == ex && ny == ey) {
                    return dist[x][y] + 1;
                }

                visited[nx][ny] = true;
                dist[nx][ny] = dist[x][y] + 1;
                queue.add(new int[]{nx, ny});
            }
        }

        return 0;
    }
}

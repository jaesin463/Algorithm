import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class Main {
    static final BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static final StringBuilder sb = new StringBuilder();
    static StringTokenizer st;
    static int w, h;
    static int[][] map;
    static boolean[][] visited;
    static final int[][] D1 = {{0, 1}, {0, -1}, {1, 0}, {-1, 0}};
    static final int[][] D2 = {{1, 1}, {1, -1}, {-1, 1}, {-1, -1}};

    public static void main(String[] args) throws IOException {
        while (readInput()) {
            getAnswer();
        }
        System.out.print(sb);
    }

    private static void getAnswer() {
        int nLand = 0;
        for (int i = 0; i < h; i++) {
            for (int j = 0; j < w; j++) {
                if (!visited[i][j] && map[i][j] == 1) {
                    nLand += 1;
                    visitedLand(i, j);
                }
            }
        }
        sb.append(nLand).append("\n");
    }

    private static void visitedLand(int r, int c) {
        Queue<int[]> q = new LinkedList<>();
        q.offer(new int[]{r, c});
        visited[r][c] = true;

        while (!q.isEmpty()) {
            int[] cur = q.poll();

            for (int i = 0; i < 4; i++) {
                int dr = cur[0] + D1[i][0];
                int dc = cur[1] + D1[i][1];

                if (possibleIdx(dr, dc) && !visited[dr][dc] && map[dr][dc] == 1) {
                    visited[dr][dc] = true;
                    q.offer(new int[]{dr, dc});
                }

                dr = cur[0] + D2[i][0];
                dc = cur[1] + D2[i][1];

                if (possibleIdx(dr, dc) && !visited[dr][dc] && map[dr][dc] == 1) {
                    visited[dr][dc] = true;
                    q.offer(new int[]{dr, dc});
                }
            }
        }
    }

    private static boolean readInput() throws IOException {
        st = new StringTokenizer(br.readLine().trim());
        w = init();
        h = init();

        if (w == 0 && h == 0)
            return false;

        map = new int[h][w];
        visited = new boolean[h][w];

        for (int i = 0; i < h; i++) {
            st = new StringTokenizer(br.readLine().trim());
            for (int j = 0; j < w; j++) {
                map[i][j] = init();
            }
        }

        return true;
    }

    private static boolean possibleIdx(int r, int c) {
        boolean flagR = r >= 0 && r < h;
        boolean flagC = c >= 0 && c < w;
        return flagR && flagC;
    }

    private static int init() throws IOException {
        if (st != null && st.hasMoreTokens())
            return Integer.parseInt(st.nextToken());
        return Integer.parseInt(br.readLine().trim());
    }
}
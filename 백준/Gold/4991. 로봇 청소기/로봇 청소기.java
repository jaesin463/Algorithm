import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.LinkedList;
import java.util.Queue;
import java.util.StringTokenizer;

public class Main {
    static class State {
        int r, c, dist, clean;

        State(int r, int c, int dist, int clean) {
            this.r = r;
            this.c = c;
            this.dist = dist;
            this.clean = clean;
        }
    }

    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringBuilder sb = new StringBuilder();
    static StringTokenizer st;
    static int w, h;
    static int nDust;
    static State start;
    static char[][] map;
    static boolean[][][] visited;
    static int[][] delta = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    public static void main(String[] args) throws IOException {
        while (true) {
            readInput();
            if (w == 0 || h == 0) break;
            sb.append(getAnswer()).append("\n");
        }
        System.out.print(sb);
    }

    private static int getAnswer() {
        visited = new boolean[h][w][(1 << nDust)];
        Queue<State> q = new LinkedList<>();

        visited[start.r][start.c][0] = true;
        q.offer(start);

        while (!q.isEmpty()) {
            State cur = q.poll();

            for (int i = 0; i < 4; i++) {
                int nr = cur.r + delta[i][0];
                int nc = cur.c + delta[i][1];
                int clean = cur.clean;

                if (!possibleIdx(nr, nc) || visited[nr][nc][cur.clean] || map[nr][nc] == 'x') continue;

                if (map[nr][nc] != '.') {
                    int dust = map[nr][nc] - '1';
                    clean |= (1 << dust);

                    if (clean == (1 << nDust) - 1) return cur.dist + 1;
                }

                visited[nr][nc][clean] = true;
                q.offer(new State(nr, nc, cur.dist + 1, clean));
            }
        }

        return -1;
    }


    private static void readInput() throws IOException {
        w = init();
        h = init();

        map = new char[h][w];
        nDust = 0;
        for (int i = 0; i < h; i++) {
            String str = br.readLine();
            for (int j = 0; j < w; j++) {
                map[i][j] = str.charAt(j);
                if (map[i][j] == 'o') {
                    start = new State(i, j, 0, 0);
                    map[i][j] = '.';
                }
                if (map[i][j] == '*') map[i][j] = (char) (++nDust + '0');
            }
        }
    }

    static boolean possibleIdx(int r, int c) {
        boolean flagR = r >= 0 && r < h;
        boolean flagC = c >= 0 && c < w;
        return flagR && flagC;
    }

    static int init() throws IOException {
        if (st == null || !st.hasMoreTokens()) {
            st = new StringTokenizer(br.readLine());
        }
        return Integer.parseInt(st.nextToken());
    }
}
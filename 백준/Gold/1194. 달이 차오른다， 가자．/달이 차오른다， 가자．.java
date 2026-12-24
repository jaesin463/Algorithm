import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.LinkedList;
import java.util.Queue;
import java.util.StringTokenizer;

public class Main {
    static class State {
        int r, c, dist, keys;

        State(int r, int c, int dist, int keys) {
            this.r = r;
            this.c = c;
            this.dist = dist;
            this.keys = keys;
        }

        void getKey(char c) {
            this.keys |= (1 << (c - 'a'));
        }

        boolean checkKeys(char c) {
            int door = (1 << (c - 'A'));
            return this.keys == (this.keys | door);
        }
    }

    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer st;
    static int N, M;
    static int startR, startC;
    static char[][] map;
    static int[] dr = {1, -1, 0, 0};
    static int[] dc = {0, 0, 1, -1};

    public static void main(String[] args) throws IOException {
        readInput();
        System.out.print(getAnswer());
    }

    private static int getAnswer() {
        Queue<State> q = new LinkedList<>();
        boolean[][][] visited = new boolean[N][M][(1 << 6)];

        q.offer(new State(startR, startC, 0, 0));
        visited[startR][startC][0] = true;

        while (!q.isEmpty()) {
            State cur = q.poll();

            for (int d = 0; d < 4; d++) {
                int nr = cur.r + dr[d];
                int nc = cur.c + dc[d];

                if (!possibleIdx(nr, nc)) continue;

                char cell = map[nr][nc];
                if (cell == '#') continue;
                if (cell == '1') return cur.dist + 1;

                int nextKeys = cur.keys;

                if (cell >= 'a' && cell <= 'f') {
                    nextKeys |= (1 << (cell - 'a'));
                } else if (cell >= 'A' && cell <= 'F') {
                    if ((nextKeys & (1 << (cell - 'A'))) == 0) continue;
                }

                if (!visited[nr][nc][nextKeys]) {
                    visited[nr][nc][nextKeys] = true;
                    q.offer(new State(nr, nc, cur.dist + 1, nextKeys));
                }
            }
        }
        return -1;
    }


    private static void readInput() throws IOException {
        N = init();
        M = init();

        map = new char[N][M];
        for (int i = 0; i < N; i++) {
            String row = br.readLine();
            for (int j = 0; j < M; j++) {
                map[i][j] = row.charAt(j);
                if (map[i][j] == '0') {
                    startR = i;
                    startC = j;
                }
            }
        }
    }

    static boolean possibleIdx(int r, int c) {
        boolean flagR = r >= 0 && r < N;
        boolean flagC = c >= 0 && c < M;
        return flagR && flagC;
    }

    static int init() throws IOException {
        if (st == null || !st.hasMoreTokens()) {
            st = new StringTokenizer(br.readLine());
        }
        return Integer.parseInt(st.nextToken());
    }
}
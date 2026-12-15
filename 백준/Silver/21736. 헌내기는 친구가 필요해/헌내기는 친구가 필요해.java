import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class Main {
    static class Position {
        int r, c;

        Position(int r, int c) {
            this.r = r;
            this.c = c;
        }
    }

    static final BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer st;
    static int N, M;
    static Position start;
    static char[][] campus;
    static boolean[][] visited;
    static int[] dr = {0, 0, 1, -1};
    static int[] dc = {1, -1, 0, 0};

    public static void main(String[] args) throws IOException {
        readInput();
        getAnswer();
    }

    private static void getAnswer() {
        Queue<Position> q = new LinkedList<>();
        visited[start.r][start.c] = true;
        q.offer(start);

        int meetPeople = 0;

        while (!q.isEmpty()) {
            Position cur = q.poll();

            if (campus[cur.r][cur.c] == 'P')
                meetPeople++;

            for (int i = 0; i < 4; i++) {
                int nr = cur.r + dr[i];
                int nc = cur.c + dc[i];

                if (possibleIdx(nr, nc) && campus[nr][nc] != 'X' && !visited[nr][nc]) {
                    visited[nr][nc] = true;
                    q.offer(new Position(nr, nc));
                }
            }
        }

        System.out.print(meetPeople == 0 ? "TT" : meetPeople);
    }

    private static void readInput() throws IOException {
        st = new StringTokenizer(br.readLine().trim());
        N = init();
        M = init();

        campus = new char[N][M];
        for (int i = 0; i < N; i++) {
            campus[i] = br.readLine().trim().toCharArray();
            if (start == null)
                for (int j = 0; j < M; j++) {
                    if (campus[i][j] == 'I') start = new Position(i, j);
                }
        }

        visited = new boolean[N][M];
    }

    private static boolean possibleIdx(int r, int c) {
        boolean flagR = r >= 0 && r < N;
        boolean flagC = c >= 0 && c < M;
        return flagR && flagC;
    }

    private static int init() throws IOException {
        if (st != null && st.hasMoreTokens())
            return Integer.parseInt(st.nextToken());
        return Integer.parseInt(br.readLine().trim());
    }
}
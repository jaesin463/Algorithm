import java.awt.*;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class Main {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer st;
    static int N, M, howCheese = 0;
    static int[][] cheese;
    static int[][] delta = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    static void melt() {
        Queue<Point> q = new LinkedList<>();
        boolean[][] visited = new boolean[N][M];

        int[][] temp = new int[N][M];
        for (int i = 0; i < N; i++)
            temp[i] = cheese[i].clone();

        Point start = new Point(0, 0);
        q.add(start);
        while (!q.isEmpty()) {
            Point now = q.poll();

            for (int i = 0; i < 4; i++) {
                int dr = now.x + delta[i][0];
                int dc = now.y + delta[i][1];

                if (index(dr, dc) && !visited[dr][dc]) {
                    visited[dr][dc] = true;
                    if (cheese[dr][dc] == 1) {
                        temp[dr][dc] = 0;
                        howCheese--;
                    } else {
                        q.add(new Point(dr, dc));
                    }
                }
            }
        }

        cheese = temp;
    }

    static void solution() throws IOException {
        int beforeCnt = 0;
        int howTime = 0;
        while (howCheese != 0) {
            beforeCnt = howCheese;
            melt();
            howTime++;
        }
        System.out.print(howTime + "\n" + beforeCnt);
    }

    static void make() throws IOException {
        st = new StringTokenizer(br.readLine());
        N = init(st);
        M = init(st);

        cheese = new int[N][M];
        for (int i = 0; i < N; i++) {
            st = new StringTokenizer(br.readLine());
            for (int j = 0; j < M; j++) {
                cheese[i][j] = init(st);
                if (cheese[i][j] == 1)
                    howCheese++;
            }
        }
    }

    public static void main(String[] args) throws IOException {
        make();
        solution();
    }

    static int init() throws IOException {
        return Integer.parseInt(br.readLine());
    }

    static int init(StringTokenizer st) throws IOException {
        return Integer.parseInt(st.nextToken());
    }

    static boolean index(int r, int c) {
        return r >= 0 && c >= 0 && r < N && c < M;
    }

}
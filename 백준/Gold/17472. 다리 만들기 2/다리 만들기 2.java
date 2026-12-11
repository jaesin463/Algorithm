import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

class Main {
    static class Edge implements Comparable<Edge> {
        int from, to, dist;

        Edge(int from, int to, int dist) {
            this.from = from;
            this.to = to;
            this.dist = dist;
        }


        @Override
        public int compareTo(Edge o) {
            return Integer.compare(this.dist, o.dist);
        }
    }

    private static final BufferedReader br = new BufferedReader((new InputStreamReader(System.in)));
    private static int N, M;
    private static byte island = 0;
    private static byte[][] map;
    private static boolean[][] visited;
    private static int[] parent;
    private static final byte[][] delta = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
    static List<Edge> edges = new ArrayList<>();


    static private void solve() {
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < M; j++) {
                if (map[i][j] != 0) getBridges(i, j, map[i][j]);
            }
        }

        Collections.sort(edges);
        parent = new int[island + 1];
        for (int i = 1; i <= island; i++) {
            parent[i] = i;
        }
        
        int totalDist = 0;
        int connectedEdges = 0;
        for (Edge e : edges) {
            if (union(e.from, e.to)) {
                totalDist += e.dist;
                connectedEdges++;
                if (connectedEdges == island - 1) {
                    break;
                }
            }
        }

        if (island <= 1 || connectedEdges != island - 1) {
            System.out.print(-1);
        } else {
            System.out.print(totalDist);
        }
    }

    private static void getBridges(int r, int c, byte label) {
        for (int d = 0; d < 4; d++) {
            int nr = r + delta[d][0];
            int nc = c + delta[d][1];
            int len = 0;

            while (possibleIdx(nr, nc)) {
                if (map[nr][nc] == label) break;
                if (map[nr][nc] > 0) {
                    if (len >= 2) edges.add(new Edge(label, map[nr][nc], len));
                    break;
                }
                len++;
                nr += delta[d][0];
                nc += delta[d][1];
            }
        }
    }


    public static void main(String[] args) throws IOException {
        make();
        solve();
    }

    private static void make() throws IOException {
        StringTokenizer st = new StringTokenizer(br.readLine().trim());
        N = init(st);
        M = init(st);

        map = new byte[N][M];
        visited = new boolean[N][M];

        for (int i = 0; i < N; i++) {
            st = new StringTokenizer(br.readLine().trim());
            for (int j = 0; j < M; j++) {
                map[i][j] = init(st);
            }
        }

        for (int i = 0; i < N; i++) {
            for (int j = 0; j < M; j++) {
                if (map[i][j] == 1 && !visited[i][j]) {
                    divideIsland(++island, i, j);
                }
            }
        }

    }

    private static void divideIsland(byte island, int r, int c) {
        Queue<int[]> q = new LinkedList<>();
        map[r][c] = island;
        visited[r][c] = true;
        q.offer(new int[]{r, c});

        while (!q.isEmpty()) {
            int[] cur = q.poll();

            for (int d = 0; d < 4; d++) {
                int nr = cur[0] + delta[d][0];
                int nc = cur[1] + delta[d][1];

                if (possibleIdx(nr, nc) && !visited[nr][nc] && map[nr][nc] == 1) {
                    visited[nr][nc] = true;
                    map[nr][nc] = island;
                    q.offer(new int[]{nr, nc});
                }
            }
        }
    }

    private static int find(int x) {
        if (parent[x] == x) return x;
        return parent[x] = find(parent[x]);
    }

    private static boolean union(int a, int b) {
        int ra = find(a);
        int rb = find(b);
        if (ra == rb) return false;
        parent[rb] = ra;
        return true;
    }

    static boolean possibleIdx(int r, int c) {
        boolean flagR = r >= 0 && r < N;
        boolean flagC = c >= 0 && c < M;
        return flagR && flagC;
    }

    static void stringTo(int[][] arr) {
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[0].length; j++) {
                System.out.print(map[i][j] + "\t");
            }
            System.out.println();
        }
    }

    static byte init(StringTokenizer st) throws IOException {
        return Byte.parseByte(st.nextToken());
    }
}

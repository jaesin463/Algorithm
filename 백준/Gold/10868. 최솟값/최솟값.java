import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
    private static final BufferedReader br = new BufferedReader((new InputStreamReader(System.in)));
    private static StringTokenizer st;
    private static int N, M;
    private static SegmentTree tree;

    public static void main(String[] args) throws IOException {
        make();
        solve();
    }

    private static void make() throws IOException {
        st = new StringTokenizer(br.readLine().trim());
        N = init(st);
        M = init(st);

        int[] arr = new int[N];

        for (int i = 0; i < N; i++) {
            arr[i] = init();
        }

        tree = new SegmentTree(arr);
    }

    static private void solve() throws IOException {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < M; i++) {
            st = new StringTokenizer(br.readLine().trim());
            sb.append(tree.query(init(st) - 1, init(st) - 1)).append("\n");
        }
        System.out.println(sb);
    }

    static int init() throws IOException {
        return Integer.parseInt(br.readLine().trim());
    }

    static int init(StringTokenizer st) throws IOException {
        return Integer.parseInt(st.nextToken());
    }

    static class SegmentTree {
        private final int n;
        private final int[] tree;

        public SegmentTree(int[] arr) {
            this.n = arr.length;
            this.tree = new int[4 * n];
            if (n > 0) {
                build(arr, 1, 0, n - 1);
            }
        }

        private void build(int[] arr, int node, int start, int end) {
            if (start == end) {
                tree[node] = arr[start];
                return;
            }
            int mid = start + (end - start >> 1);
            build(arr, node << 1, start, mid);
            build(arr, (node << 1) + 1, mid + 1, end);
            tree[node] = Math.min(tree[node << 1], tree[(node << 1) + 1]);
        }

        public int query(int left, int right) {
            if (left > right || left < 0 || right >= n) {
                throw new IllegalArgumentException("유효하지 않은 구간입니다.");
            }
            return query(1, 0, n - 1, left, right);
        }

        private int query(int node, int start, int end, int left, int right) {
            // 1. 현재 구간이 질의 구간과 완전히 겹치지 않는 경우
            if (right < start || end < left) {
                return Integer.MAX_VALUE;
            }
            // 2. 현재 구간이 질의 구간에 완전히 포함되는 경우
            if (left <= start && end <= right) {
                return tree[node];
            }
            // 3. 일부만 겹치는 경우 양쪽으로 분할 탐색
            int mid = start + (end - start) / 2;
            int leftMin = query(node * 2, start, mid, left, right);
            int rightMin = query(node * 2 + 1, mid + 1, end, left, right);
            return Math.min(leftMin, rightMin);
        }
    }

}
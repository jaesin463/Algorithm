import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
    private static final BufferedReader br = new BufferedReader((new InputStreamReader(System.in)));
    private static StringTokenizer st;
    private static int N, Q;
    private static SegmentTree tree;

    public static void main(String[] args) throws IOException {
        make();
        solve();
    }

    private static void make() throws IOException {
        st = new StringTokenizer(br.readLine().trim());
        N = init(st);
        Q = init(st);

        st = new StringTokenizer(br.readLine().trim());
        int[] arr = new int[N];
        for (int i = 0; i < N; i++) {
            arr[i] = init(st);
        }
        tree = new SegmentTree(arr);
    }

    static private void solve() throws IOException {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < Q; i++) {
            st = new StringTokenizer(br.readLine().trim());

            int left = init(st) - 1;
            int right = init(st) - 1;
            int idx = init(st) - 1;
            int val = init(st);

            if (left > right) {
                int temp = left;
                left = right;
                right = temp;
            }

            sb.append(tree.query(left, right)).append("\n");
            tree.update(idx, val);
        }
        System.out.print(sb);
    }

    static int init(StringTokenizer st) throws IOException {
        return Integer.parseInt(st.nextToken());
    }

    static class SegmentTree {
        private final int size;
        private final long[] tree;

        public SegmentTree(int[] arr) {
            this.size = arr.length;
            this.tree = new long[4 * size];
            if (size > 0) {
                build(arr, 1, 0, size - 1);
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
            tree[node] = tree[node << 1] + tree[(node << 1) + 1];
        }

        public long query(int left, int right) {
            if (left > right || left < 0 || right >= size) {
                throw new IllegalArgumentException("유효하지 않은 구간입니다.");
            }
            return query(1, 0, size - 1, left, right);
        }

        private long query(int node, int start, int end, int left, int right) {
            if (right < start || end < left) {
                return 0;
            }
            if (left <= start && end <= right) {
                return tree[node];
            }
            int mid = start + (end - start) / 2;
            long leftSum = query(node * 2, start, mid, left, right);
            long rightSum = query(node * 2 + 1, mid + 1, end, left, right);
            return leftSum + rightSum;
        }

        public void update(int idx, int newVal) {
            if (idx < 0 || idx >= size) {
                throw new IllegalArgumentException("유효하지 않은 인덱스입니다.");
            }
            update(1, 0, size - 1, idx, newVal);
        }

        private void update(int node, int start, int end, int idx, int newVal) {
            if (start == end) {
                tree[node] = newVal;
                return;
            }
            int mid = start + ((end - start) >> 1);
            if (idx <= mid) {
                update(node << 1, start, mid, idx, newVal);
            } else {
                update((node << 1) + 1, mid + 1, end, idx, newVal);
            }
            tree[node] = tree[node << 1] + tree[(node << 1) + 1];
        }
    }

}

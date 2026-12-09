import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
    private static final BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

    public static void main(String[] args) throws IOException {
        StringTokenizer st = new StringTokenizer(br.readLine().trim());
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());

        SegmentTree tree = new SegmentTree(n);
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < m; i++) {
            st = new StringTokenizer(br.readLine().trim());
            int op = Integer.parseInt(st.nextToken());
            int a = Integer.parseInt(st.nextToken());
            int b = Integer.parseInt(st.nextToken());

            if (op == 0) {
                int left = a - 1;
                int right = b - 1;
                if (left > right) {
                    int tmp = left;
                    left = right;
                    right = tmp;
                }
                sb.append(tree.query(left, right)).append('\n');
                if (sb.length() >= 65536) {
                    System.out.print(sb);
                    sb.setLength(0);
                }
            } else {
                tree.update(a - 1, b);
            }
        }

        if (sb.length() > 0) {
            System.out.print(sb);
        }
    }

    static class SegmentTree {
        private final int size;
        private final long[] tree;

        public SegmentTree(int n) {
            int s = 1;
            while (s < n) {
                s <<= 1;
            }
            this.size = s;
            this.tree = new long[size << 1];
        }

        public void update(int idx, int newVal) {
            int pos = size + idx;
            tree[pos] = newVal;
            pos >>= 1;
            while (pos >= 1) {
                tree[pos] = tree[pos << 1] + tree[(pos << 1) + 1];
                pos >>= 1;
            }
        }

        public long query(int left, int right) {
            int l = size + left;
            int r = size + right;
            long sum = 0L;

            while (l <= r) {
                if ((l & 1) == 1) {
                    sum += tree[l++];
                }
                if ((r & 1) == 0) {
                    sum += tree[r--];
                }
                l >>= 1;
                r >>= 1;
            }
            return sum;
        }
    }
}
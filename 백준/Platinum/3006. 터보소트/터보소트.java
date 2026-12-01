import java.util.*;
import java.io.*;

public class Main {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringBuilder sb = new StringBuilder();
    static StringTokenizer st;
    static final int MAX_N = 100000;
    static final int MAX_TREE_SIZE = 1 << 19;
    static int N;
    static int[] pos;
    static int[] tree;

    public static void initTree(int n, int s, int e) {
        tree[n] = 0;
        if (s == e) return;
        int L = n * 2, R = L + 1, m = (s + e) / 2;
        initTree(L, s, m);
        initTree(R, m + 1, e);
    }

    public static int query(int idx, int start, int end, int queryLeft, int queryRight) {
        if (queryRight < start || end < queryLeft)
            return 0;
        if (queryLeft <= start && end <= queryRight)
            return tree[idx];
        int mid = (start + end) / 2;
        int L = idx * 2;
        int R = L + 1;
        return query(L, start, mid, queryLeft, queryRight) + query(R, mid + 1, end, queryLeft, queryRight);
    }

    public static void update(int n, int s, int e, int idx, int val) {
        if (s == e) {
            tree[n] = val;
            return;
        }
        int L = n * 2, R = L + 1, m = (s + e) / 2;
        if (idx > m) update(R, m + 1, e, idx, val);
        else update(L, s, m, idx, val);
        tree[n] = tree[L] + tree[R];
    }

    public static void make() throws IOException {
        N = init();
        pos = new int[MAX_N + 10];
        tree = new int[MAX_TREE_SIZE];
        int target;
        for (int i = 1; i <= N; i++) {
            target = init();
            pos[target] = i;
        }
        initTree(1, 1, N);
        for (int i = 1; i <= N; i++) {
            update(1, 1, N, pos[i], 1);
        }
    }

    public static void solution() {
        int left = 1, right = N;
        int mid = (left + right) / 2;
        int l = 1, r = N;
        int total = N;
        while (total-- > 0) {
            if (l <= mid) {
                sb.append(query(1, 1, N, 1, pos[l] - 1)).append("\n");
                update(1, 1, N, pos[l], 0);
                l++;
            }
            if (r >= mid + 1) {
                sb.append(query(1, 1, N, pos[r] + 1, N)).append("\n");
                update(1, 1, N, pos[r], 0);
                r--;
            }
        }
        System.out.println(sb);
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

}
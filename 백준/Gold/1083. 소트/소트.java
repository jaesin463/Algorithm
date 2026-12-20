import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer st;
    static int N, S;
    static int[] arr;

    public static void main(String[] args) throws IOException {
        readInput();
        getAnswer();
    }

    private static void getAnswer() {
        for (int i = 0; i < N && S > 0; i++) {
            int maxIdx = findMax(i, Math.min(N - 1, i + S));
            int cost = maxIdx - i;

            if (cost > 0) {
                moveFront(i, maxIdx);
                S -= cost;
            }
        }

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < arr.length; i++) {
            if (i > 0) sb.append(' ');
            sb.append(arr[i]);
        }
        System.out.print(sb);
    }

    private static int findMax(int left, int right) {
        int maxIdx = left;
        for (int j = left + 1; j <= right; j++) {
            if (arr[j] > arr[maxIdx]) {
                maxIdx = j;
            }
        }
        return maxIdx;
    }

    private static void moveFront(int targetIdx, int currentIdx) {
        int value = arr[currentIdx];
        for (int j = currentIdx; j > targetIdx; j--) {
            arr[j] = arr[j - 1];
        }
        arr[targetIdx] = value;
    }

    private static void readInput() throws IOException {
        N = init();
        arr = new int[N];
        for (int i = 0; i < N; i++) {
            arr[i] = init();
        }
        S = init();
    }

    static int init() throws IOException {
        if (st == null || !st.hasMoreTokens()) {
            st = new StringTokenizer(br.readLine());
        }
        return Integer.parseInt(st.nextToken());
    }
}
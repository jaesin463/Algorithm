import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

class Main {
    private static final BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    private static StringTokenizer st;
    private static int N;
    private static int[] W, E;

    public static void main(String[] args) throws IOException {
        N = Integer.parseInt(br.readLine().trim());
        inputValue(W = new int[N + 1]);
        inputValue(E = new int[N + 1]);
        solve();
    }

    private static void inputValue(int[] arr) throws IOException {
        st = new StringTokenizer(br.readLine());
        for (int i = 1; i < N + 1; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
        }
    }

    private static void solve() {
        long[] prices = new long[N + 1];
        Arrays.fill(prices, 1, N + 1, Long.MAX_VALUE);

        for (int part = 1; part < N + 1; part++) {
            prices[part] = getPrice(part, prices, 0, 0);
        }

        System.out.print(prices[N]);
    }

    private static long getPrice(int part, long[] prices, long maxW, long maxE) {
        for (int j = part; j > 0; j--) {
            maxW = Math.max(maxW, W[j]);
            maxE = Math.max(maxE, E[j]);
            prices[part] = Math.min(prices[part], prices[j - 1] + maxW * maxE);
        }

        return prices[part];
    }
}
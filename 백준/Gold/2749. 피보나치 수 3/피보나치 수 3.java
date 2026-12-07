import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
    private static final BufferedReader br = new BufferedReader((new InputStreamReader(System.in)));
    private static StringTokenizer st;
    private static final int M = 1_000_000;

    public static void main(String[] args) throws IOException {
        solve(init());
    }

    static private void solve(long N) {
        int period = getPeriod(M);
        N %= period;
        int[] fibonacci = new int[(int) N + 1];

        fibonacci[0] = 0;
        fibonacci[1] = 1;

        for (int i = 2; i < N + 1; i++) {
            fibonacci[i] = (fibonacci[i - 1] + fibonacci[i - 2]) % M;
        }
        
        System.out.print(fibonacci[(int) N]);
    }

    static private int getPeriod(long m) {
        if (m == 1) return 1;

        long prev = 0;
        long curr = 1;
        int period = 0;

        while (true) {
            long next = (prev + curr) % m;
            prev = curr;
            curr = next;
            period++;

            if (prev == 0 && curr == 1)
                return period;
        }
    }

    static long init() throws IOException {
        return Long.parseLong(br.readLine().trim());
    }
}

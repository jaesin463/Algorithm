import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
    private static final BufferedReader br = new BufferedReader((new InputStreamReader(System.in)));
    private static StringTokenizer st;

    public static void main(String[] args) throws IOException {
        solve(init());
    }

    static private void solve(int N) {
        long[] fibonacci = new long[N + 1];
        fibonacci[0] = 0;
        fibonacci[1] = 1;
        for (int i = 2; i < N + 1; i++) {
            fibonacci[i] = fibonacci[i - 1] + fibonacci[i - 2];
        }
        System.out.print(fibonacci[N]);
    }

    static int init() throws IOException {
        return Integer.parseInt(br.readLine().trim());
    }
}

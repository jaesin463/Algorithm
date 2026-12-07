import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.math.BigInteger;

class Main {
    private static final BufferedReader br = new BufferedReader((new InputStreamReader(System.in)));

    public static void main(String[] args) throws IOException {
        System.out.print(solve(init()));
    }

    static private BigInteger solve(long N) {
        if (N == 0) return BigInteger.ZERO;

        BigInteger[] fibonacci = new BigInteger[(int) N + 1];
        fibonacci[0] = BigInteger.ZERO;
        fibonacci[1] = BigInteger.ONE;

        for (int i = 2; i < N + 1; i++) {
            fibonacci[i] = fibonacci[i - 1].add(fibonacci[i - 2]);
        }

        return fibonacci[(int) N];
    }

    static long init() throws IOException {
        return Long.parseLong(br.readLine().trim());
    }
}

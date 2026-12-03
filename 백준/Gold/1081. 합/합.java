import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
    private static final BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    private static StringTokenizer st;
    private static int L, U;

    public static void main(String[] args) throws IOException {
        init();
        // sum(0 ~ U까지 합) - sum(0 ~ L-1) = sum(L ~ U)
        System.out.println(sumOfDigits(U) - sumOfDigits(L - 1));
    }

    private static void init() throws IOException {
        st = new StringTokenizer(br.readLine().trim());
        L = Integer.parseInt(st.nextToken());
        U = Integer.parseInt(st.nextToken());
    }

    public static long sumOfDigits(long n) {
        if (n <= 0) {
            return 0;
        }

        long total = 0L;

        // d = 자릿수 (1 -> 10 -> 100 -> 1000 ...)
        for (long d = 1; d <= n; d *= 10) {
            // 예시) 131 : d = 2
            long higher = n / (d * 10); // 현재 자리보다 앞의 숫자
            long curr = (n / d) % 10;   // 현재 자리의 숫자
            long lower = n % d;         // 현재 자리보다 뒤의 숫자

            // 1. 0 ~ 9(합 45) 세트 d번 반복
            // 예시) 100이 있으니까 0 ~ 9 까지 10번 (1의 자리 변경 횟수)
            total += higher * 45 * d;

            // 2. 0 ~ curr-1는 d번
            // 예시) curr = 3 그러니까 0, 1, 2는 10번씩
            total += (curr * (curr - 1) / 2) * d;

            // 3. curr는 n(0 ~ lower)번
            // 예시) curr = 3, lower = 1 그러니까 3은 2번
            total += curr * (lower + 1);
        }

        return total;
    }
}
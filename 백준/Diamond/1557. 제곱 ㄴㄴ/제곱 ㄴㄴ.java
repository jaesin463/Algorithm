import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
    private static final BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    private static StringTokenizer st;
    static long MAX_ANS;
    static int MAX_SQRT;
    private static int K;
    private static int[] mobius;

    public static void main(String[] args) throws IOException {
        init();
        solve();
    }

    private static void init() throws IOException {
        K = Integer.parseInt(br.readLine().trim());
        MAX_ANS = (long) K << 1;
        MAX_SQRT = (int) Math.sqrt(MAX_ANS) + 1;
        mobius = new int[MAX_SQRT + 1];
        initMobius();
    }

    private static void solve() {
        long left = 1;
        long right = MAX_ANS;
        long answer = right;

        while (left <= right) {
            long mid = left + ((right - left) >> 1);

            if (countSquareFree(mid) >= K) {
                answer = mid;
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }

        System.out.print(answer);
    }

    private static void initMobius() {
        mobius[1] = 1;
        for (int i = 1; i <= MAX_SQRT; i++) {
            if (mobius[i] != 0) {
                for (int j = i << 1; j <= MAX_SQRT; j += i) {
                    mobius[j] -= mobius[i];
                }
            }
        }
    }

    // x 이하의 제곱ㄴㄴ수 개수를 반환하는 함수
    static long countSquareFree(long x) {
        long count = 0;
        for (long i = 1; i * i <= x; i++) {
            if (mobius[(int) i] != 0) {
                count += mobius[(int) i] * (x / (i * i));
            }
        }
        return count;
    }
}
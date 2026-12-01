import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

/*  시작 직선 y = ax 일 때,
    k번 반사 후  y = a ( (-1^k)x + 2m * (k + 1)/2 )

 */

class Main {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer st;
    static int N, M, K;
    static int Max;

    static class Slope {
        final long dx;
        final long dy;

        Slope (long dx, long dy) {
            long gcd = gcd(dx, dy);
            this.dx = dx / gcd;
            this.dy = dy / gcd;
        }

        private long gcd(long a, long b) {
            while ( b!= 0) {
                long temp = a % b;
                a = b;
                b = temp;
            }
            return a;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o ) return true;
            if (!(o instanceof Slope)) return false;
            Slope slope = (Slope) o;
            return dx == slope.dx && dy == slope.dy;
        }

        @Override
        public int hashCode() {
            return Long.hashCode(dx) * 31 + Long.hashCode(dy);
        }
    }

    static void solve() throws IOException {
        Map<Slope, Integer> slopeCounts = new HashMap<>();

        for(int i = 0; i < N; i++) {
            st = new StringTokenizer(br.readLine());
            long x = Long.parseLong(st.nextToken());
            long y = Long.parseLong(st.nextToken());

            for ( int k = 0; k < K; k++ ) {
                long refX = k * M + ((k % 2 == 0) ? x : M - x);
                Slope slope = new Slope(refX, y);

                int count = slopeCounts.getOrDefault(slope, 0) + 1;
                slopeCounts.put(slope, count);

                Max = Math.max(Max, count);
            }
        }

        System.out.print(Max);
    }

    public static void main(String[] args) throws IOException {
        make();
        solve();
    }

    static void make() throws IOException {
        st = new StringTokenizer(br.readLine());
        N = init(st);   // 센서의 수
        M = init(st);   // 벽의 너비
        K = init(st);   // 최대 반사 횟수
    }

    static int init() throws IOException {
        return Integer.parseInt(br.readLine());
    }

    static int init(StringTokenizer st) {
        return Integer.parseInt(st.nextToken());
    }
}
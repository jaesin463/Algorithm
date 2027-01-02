import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    static int n;
    static long[] x, y;
    static long totalX, totalY;
    static double minLen;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(br.readLine().trim());
        StringBuilder sb = new StringBuilder();

        while (t-- > 0) {
            n = Integer.parseInt(br.readLine().trim());
            x = new long[n];
            y = new long[n];
            totalX = 0;
            totalY = 0;

            for (int i = 0; i < n; i++) {
                StringTokenizer st = new StringTokenizer(br.readLine());
                x[i] = Long.parseLong(st.nextToken());
                y[i] = Long.parseLong(st.nextToken());
                totalX += x[i];
                totalY += y[i];
            }

            minLen = Double.MAX_VALUE;
            comb(0, 0, 0, 0);
            sb.append(String.format("%.12f%n", minLen));
        }

        System.out.print(sb);
    }

    static void comb(int idx, int count, long sumX, long sumY) {
        if (count == n / 2) {
            long vx = 2 * sumX - totalX;
            long vy = 2 * sumY - totalY;
            double dist = Math.hypot(vx, vy);
            if (dist < minLen) {
                minLen = dist;
            }
            return;
        }
        if (idx == n) {
            return;
        }

        comb(idx + 1, count + 1, sumX + x[idx], sumY + y[idx]);
        comb(idx + 1, count, sumX, sumY);
    }
}

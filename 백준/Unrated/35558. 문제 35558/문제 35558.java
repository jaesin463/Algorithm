import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    static int R, C, stride;
    static int[] grid, pref, left, right, down;

    public static void main(String[] args) throws IOException {
        readInput();
        getAnswer();
    }

    private static void getAnswer() {
        cntOnes();
        long ans = 0;
        for (int r = 0; r < R; r++) {
            int base = r * C;

            for (int mid = 0; mid < C; mid++) {
                int idx = base + mid;

                if (left[idx] < 2 ||
                        right[idx] < 2 ||
                        down[idx] < 3) continue;

                int hi = Math.min(
                        Math.min(left[idx] - 1, right[idx] - 1),
                        (down[idx] - 1) / 2
                );

                int lo = 1;
                int best = 0;

                while (lo <= hi) {
                    int k = (lo + hi) >>> 1;
                    int L = 2 * k + 1;

                    int r2 = r + L;
                    int c1 = mid - k;
                    int c2 = mid + k + 1;

                    int ones =
                            pref[r2 * stride + c2]
                                    - pref[r * stride + c2]
                                    - pref[r2 * stride + c1]
                                    + pref[r * stride + c1];

                    if (ones == 2 * L - 1) {
                        best = k;
                        lo = k + 1;
                    } else {
                        hi = k - 1;
                    }
                }

                ans += best;
            }
        }

        System.out.print("T~" + ans);
    }

    private static void cntOnes() {
        for (int r = 0; r < R; r++) {
            int base = r * C;

            for (int c = 0; c < C; c++) {
                int idx = base + c;

                if (grid[idx] == 1) {
                    left[idx] = 1 + (c > 0 ? left[idx - 1] : 0);
                }
            }
        }
        for (int r = R - 1; r >= 0; r--) {
            int base = r * C;
            for (int c = C - 1; c >= 0; c--) {
                int idx = base + c;
                if (grid[idx] == 1) {
                    right[idx] = 1 + (c + 1 < C ? right[idx + 1] : 0);
                    down[idx] = 1 + (r + 1 < R ? down[idx + C] : 0);
                }
            }
        }
    }

    private static void readInput() throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        R = Integer.parseInt(st.nextToken());
        C = Integer.parseInt(st.nextToken());

        int size = R * C;
        grid = new int[size];
        pref = new int[(R + 1) * (C + 1)];
        left = new int[size];
        right = new int[size];
        down = new int[size];

        stride = C + 1;

        for (int r = 0; r < R; r++) {
            String str = br.readLine();
            int rPref = (r + 1) * stride;
            int prPref = r * stride;
            int base = r * C;

            for (int c = 0; c < C; c++) {
                int v = str.charAt(c) - '0';
                grid[base + c] = v;
                pref[rPref + (c + 1)] =
                        v
                                + pref[prPref + (c + 1)]
                                + pref[rPref + c]
                                - pref[prPref + c];
            }
        }
    }
}
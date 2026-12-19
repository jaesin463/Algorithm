import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class Main {
    static final BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer st;
    static int r1, c1;
    static int r2, c2;
    static int[] dr = {0, -1, 0, 1};
    static int[] dc = {1, 0, -1, 0};

    public static void main(String[] args) throws IOException {
        readInput();
        getAnswer();
    }

    private static void getAnswer() {
        StringBuilder sb = new StringBuilder();

        int rows = r2 - r1 + 1;
        int cols = c2 - c1 + 1;
        int[][] grid = new int[rows][cols];
        int maxVal = makeTornado(grid);

        int maxLen = String.valueOf(maxVal).length();
        String format = "%" + maxLen + "d ";

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                sb.append(String.format(format, grid[i][j]));
            }
            sb.setLength(sb.length() - 1); // 줄 끝 불필요한 공백 제거
            sb.append('\n');
        }

        System.out.print(sb);
    }

    private static int makeTornado(int[][] grid) {
        int maxVal = 0;
        for (int r = r1; r <= r2; r++) {
            for (int c = c1; c <= c2; c++) {
                int val = getValue(r, c);
                grid[r - r1][c - c1] = val;
                if (val > maxVal) maxVal = val;
            }
        }
        return maxVal;
    }

    private static int getValue(int r, int c) {
        int k = Math.max(Math.abs(r), Math.abs(c));
        int max = (2 * k + 1) * (2 * k + 1);

        if (r == k) {
            return max - (k - c);
        } else if (c == -k) {
            return max - 2 * k - (k - r);
        } else if (r == -k) {
            return max - 4 * k - (c + k);
        } else {
            return max - 6 * k - (r + k);
        }
    }

    private static void readInput() throws IOException {
        st = new StringTokenizer(br.readLine().trim());
        r1 = init();
        c1 = init();
        r2 = init();
        c2 = init();
    }

    private static int init() throws IOException {
        if (st != null && st.hasMoreTokens())
            return Integer.parseInt(st.nextToken());
        return Integer.parseInt(br.readLine().trim());
    }
}
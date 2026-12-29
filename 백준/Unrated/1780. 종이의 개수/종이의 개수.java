import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    private static int[][] board;
    private static int minusOneCount = 0;
    private static int zeroCount = 0;
    private static int oneCount = 0;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        board = new int[n][n];

        for (int i = 0; i < n; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            for (int j = 0; j < n; j++) {
                board[i][j] = Integer.parseInt(st.nextToken());
            }
        }

        divide(0, 0, n);

        StringBuilder sb = new StringBuilder();
        sb.append(minusOneCount).append('\n')
          .append(zeroCount).append('\n')
          .append(oneCount);
        System.out.println(sb);
    }

    private static void divide(int row, int col, int size) {
        if (isUniform(row, col, size)) {
            int value = board[row][col];
            if (value == -1) {
                minusOneCount++;
            } else if (value == 0) {
                zeroCount++;
            } else {
                oneCount++;
            }
            return;
        }

        int nextSize = size / 3;
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                divide(row + r * nextSize, col + c * nextSize, nextSize);
            }
        }
    }

    private static boolean isUniform(int row, int col, int size) {
        int base = board[row][col];
        for (int i = row; i < row + size; i++) {
            for (int j = col; j < col + size; j++) {
                if (board[i][j] != base) {
                    return false;
                }
            }
        }
        return true;
    }
}

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
    static char[][] map;
    static StringBuilder sb = new StringBuilder();

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine().trim());
        map = new char[n][n];

        for (int i = 0; i < n; i++) {
            map[i] = br.readLine().trim().toCharArray();
        }

        compress(0, 0, n);
        System.out.println(sb.toString());
    }

    static void compress(int r, int c, int size) {
        if (isUniform(r, c, size)) {
            sb.append(map[r][c]);
            return;
        }

        int half = size / 2;
        sb.append('(');
        compress(r, c, half);
        compress(r, c + half, half);
        compress(r + half, c, half);
        compress(r + half, c + half, half);
        sb.append(')');
    }

    static boolean isUniform(int r, int c, int size) {
        char base = map[r][c];
        for (int i = r; i < r + size; i++) {
            for (int j = c; j < c + size; j++) {
                if (map[i][j] != base) {
                    return false;
                }
            }
        }
        return true;
    }
}

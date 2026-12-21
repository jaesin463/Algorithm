import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer st;
    static int N;

    public static void main(String[] args) throws IOException {
        readInput();
        getAnswer();
    }

    private static void getAnswer() {
        StringBuilder sb = new StringBuilder();
        for (int i = 1; i < 2 * N + 1; i++) {
            slash(sb, i);
            angle(sb, i > N ? 2 * N - i + 1 : i);
            sb.append("\n");
        }

        System.out.print(sb);
    }

    private static void slash(StringBuilder sb, int n) {
        sb.append(" ".repeat(2 * N - n));
        sb.append("*");
        sb.append(" ".repeat(n));
    }

    private static void angle(StringBuilder sb, int n) {
        sb.append(" ".repeat(N - n));
        sb.append("*");
        sb.append(" ".repeat(2 * n - 1));
        sb.append("*");
        sb.append(" ".repeat(N - n));
    }

    private static void readInput() throws IOException {
        N = init();
    }

    static int init() throws IOException {
        if (st == null || !st.hasMoreTokens()) {
            st = new StringTokenizer(br.readLine());
        }
        return Integer.parseInt(st.nextToken());
    }
}
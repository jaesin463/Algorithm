import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer st;
    static int N, M;
    static int[] arr;

    public static void main(String[] args) throws IOException {
        readInput();
        getAnswer();
    }

    private static void getAnswer() throws IOException {
        StringBuilder sb = new StringBuilder();
        st = new StringTokenizer(br.readLine());
        for (int i = 1; i <= M; i++) {
            int cm = Integer.parseInt(st.nextToken()) - 1;

            int a = arr[cm];
            int b = arr[cm + 1];

            if (a + b == N + 1) {
                sb.append(i).append(" ");
            }

            arr[cm] = b;
            arr[cm + 1] = a;
        }

        System.out.print(sb);
    }

    private static void readInput() throws IOException {
        st = new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken());
        M = N * (N - 1) / 2;

        arr = new int[N];
        for (int i = 0; i < N; i++) {
            arr[i] = i + 1;
        }
    }
}
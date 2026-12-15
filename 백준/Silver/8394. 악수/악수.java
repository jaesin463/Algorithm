import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class Main {
    static final BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer st;
    static int N;
    static int[] factorial;
    static int[] combine;
    static final double sqrtFive = Math.sqrt(5);

    public static void main(String[] args) throws IOException {
        readInput();
        getAnswer();
    }

    private static void getAnswer() {
        int idx = (N + 1) % 60;
        if (idx == 0) {
            System.out.print(0);
            return;
        }

        int a = 0;
        int b = 1;
        for (int i = 2; i <= idx; i++) {
            int next = (a + b) % 10;
            a = b;
            b = next;
        }
        System.out.print(b);
    }

    private static void readInput() throws IOException {
        N = init();
    }

    private static int init() throws IOException {
        if (st != null && st.hasMoreTokens())
            return Integer.parseInt(st.nextToken());
        return Integer.parseInt(br.readLine().trim());
    }
}
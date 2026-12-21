import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    static final char[] basic = {
            'a', 'n', 't', 'i', 'c'
    };

    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer st;
    static int N, K, answer = 0;
    static int[] word;

    public static void main(String[] args) throws IOException {
        readInput();
        getAnswer();
    }

    private static void getAnswer() {
        int mask = base();
        test(0, 5, mask);
        System.out.print(answer);
    }

    private static void test(int idx, int cnt, int mask) {
        if (cnt == K) {
            int canRead = 0;
            for (int i = 0; i < N; i++)
                if (mask == (mask | word[i])) canRead++;
            answer = Math.max(answer, canRead);
            return;
        }

        for (int i = idx; i < 27; i++)
            if ((mask & (1 << i)) == 0)
                test(i + 1, cnt + 1, mask | (1 << i));
    }

    private static int base() {
        int mask = 0;
        for (char c : basic) {
            mask |= 1 << (c - 'a');
        }
        return mask;
    }

    private static void readInput() throws IOException {
        N = init();
        K = init();
        word = new int[N];
        for (int i = 0; i < N; i++) {
            String str = br.readLine();
            int mask = 0;
            for (int j = 0; j < str.length(); j++) {
                mask |= 1 << (str.charAt(j) - 'a');
            }
            word[i] = mask;
        }
    }

    static int init() throws IOException {
        if (st == null || !st.hasMoreTokens()) {
            st = new StringTokenizer(br.readLine());
        }
        return Integer.parseInt(st.nextToken());
    }
}
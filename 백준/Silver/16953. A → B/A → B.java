import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class Main {
    static final BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer st;
    static int A, B;

    public static void main(String[] args) throws IOException {
        readInput();
        getAnswer();
    }

    private static void getAnswer() {
        int cnt = 1;
        while (A < B) {
            if (B % 2 == 1)
                if (B % 10 == 1) B /= 10;
                else break;
            else B >>= 1;
            cnt++;
        }

        System.out.print(A == B ? cnt : -1);
    }

    private static void readInput() throws IOException {
        st = new StringTokenizer(br.readLine().trim());
        A = init();
        B = init();
    }

    private static int init() throws IOException {
        if (st != null && st.hasMoreTokens())
            return Integer.parseInt(st.nextToken());
        return Integer.parseInt(br.readLine().trim());
    }
}
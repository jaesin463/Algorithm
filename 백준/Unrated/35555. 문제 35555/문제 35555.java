import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class Main {
    static final BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer st;
    static int N, Q;

    public static void main(String[] args) throws IOException {
        readInput();
        getAnswer();
    }

    private static void getAnswer() throws IOException {
        BitSet no = new BitSet(N);
        BitSet cheon = new BitSet(N);
        int max = 0;

        for (int i = 0; i < Q; i++) {
            st = new StringTokenizer(br.readLine().trim());
            int op = init();
            int cm = init();
            switch (op) {
                // 수정
                case 0:
                    no.clear(cm);
                    cheon.clear(cm);
                    break;
                // 노교수
                case 1:
                    no.set(cm);
                    break;
                // 천교수
                case 2:
                    cheon.set(cm);
                    break;
            }
            BitSet temp = (BitSet) no.clone(); // bs1 복사
            temp.and(cheon);
            max = Math.max(max, temp.cardinality());
        }

        System.out.print(max);
    }

    private static void readInput() throws IOException {
        st = new StringTokenizer(br.readLine().trim());
        N = init();
        Q = init();
    }

    private static int init() throws IOException {
        if (st != null && st.hasMoreTokens())
            return Integer.parseInt(st.nextToken());
        return Integer.parseInt(br.readLine().trim());
    }
}
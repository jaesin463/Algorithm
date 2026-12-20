import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class Main {
    static final String[] STR = {
            "ah yeah?",
            "umm...",
            "anyo anyo anyo?"
    };
    static final BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer st;
    static int c;
    static Long K;
    static List<Long> len = new ArrayList<>();
    static List<long[]> cnt = new ArrayList<>();

    public static void main(String[] args) throws IOException {
        readInput();
        if (cnt.get(0)[c] + cnt.get(1)[c] + cnt.get(2)[c] == 0) {
            System.out.print(-1);
            return;
        }
        getAnswer();
    }

    private static void getAnswer() {
        int n = 2;
        while (cnt.get(n)[c] < K) {
            appendNext();
            n++;
        }

        System.out.print(findPos(n, K));
    }

    private static long findPos(int idx, long k) {
        if (idx < 3) {
            String s = STR[idx];
            long seen = 0;
            for (int i = 0; i < s.length(); i++) {
                if (s.charAt(i) == c && ++seen == k) {
                    return i + 1L;
                }
            }
            return -1L;
        }

        long c1 = cnt.get(idx - 1)[c];
        if (k <= c1) {
            return findPos(idx - 1, k);
        }

        long c2 = cnt.get(idx - 2)[c];
        long c12 = c1 + c2;
        if (k <= c12) {
            return len.get(idx - 1) + findPos(idx - 2, k - c1);
        }

        return len.get(idx - 1) + len.get(idx - 2) + findPos(idx - 3, k - c12);
    }

    static void appendNext() {
        int n = len.size();
        len.add(len.get(n - 1) + len.get(n - 2) + len.get(n - 3));

        long[] c1 = cnt.get(n - 1);
        long[] c2 = cnt.get(n - 2);
        long[] c3 = cnt.get(n - 3);
        long[] cur = new long[128];

        for (int ch = 33; ch <= 126; ch++) {
            cur[ch] = c1[ch] + c2[ch] + c3[ch];
        }
        cnt.add(cur);
    }

    private static void readInput() throws IOException {
        st = new StringTokenizer(br.readLine().trim());
        c = st.nextToken().charAt(0);
        K = Long.parseLong(st.nextToken());

        initBase();
    }

    private static void initBase() {
        for (String s : STR) {
            len.add((long) s.length());
            long[] freq = new long[128];
            for (int i = 0; i < s.length(); i++) {
                freq[s.charAt(i)]++;
            }
            cnt.add(freq);
        }
    }
}
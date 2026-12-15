import javax.swing.text.Position;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class Main {
    static final BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer st;
    static int N, M;
    static int find;
    static String input;

    public static void main(String[] args) throws IOException {
        readInput();
        getAnswer();
    }

    private static void getAnswer() {
        Deque<Character> dq = new ArrayDeque<>();

        int start = -1;
        for (int i = 0; i < M; i++) {
            if (input.charAt(i) == 'I') {
                start = i;
                dq.offerLast('I');
                break;
            }
        }

        if (start == -1) {
            System.out.print(0);
            return;
        }

        int answer = 0;
        for (int i = start; i < M; i++) {
            char cur = input.charAt(i);

            if (dq.isEmpty()) {
                if (cur == 'I') dq.offerLast(cur);
                continue;
            }

            if (dq.peekLast() == cur) {
                dq.clear();
                if (cur == 'I')
                    dq.offerLast(cur);
                continue;
            }

            dq.offerLast(cur);

            if (dq.size() == find) {
                answer++;
                dq.pollFirst();
                dq.pollFirst();
            }
        }

        System.out.print(answer);
    }

    private static void readInput() throws IOException {
        N = init();
        M = init();

        find = 2 * N + 1;

        input = br.readLine().trim();
    }

    private static int init() throws IOException {
        if (st != null && st.hasMoreTokens())
            return Integer.parseInt(st.nextToken());
        return Integer.parseInt(br.readLine().trim());
    }
}
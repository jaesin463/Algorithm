import javax.swing.text.Position;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class Main {
    static final BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer st;
    static int N;
    static int[] hulu;
    static final Map<Integer, Integer> fruits = new HashMap<>();

    public static void main(String[] args) throws IOException {
        readInput();
        getAnswer();
    }

    private static void getAnswer() {
        int left = 0;
        int maxLen = 0;

        for (int right = 0; right < N; right++) {
            fruits.put(hulu[right], fruits.getOrDefault(hulu[right], 0) + 1);

            while (fruits.size() > 2) {
                fruits.put(hulu[left], fruits.get(hulu[left]) - 1);
                if (fruits.get(hulu[left]) == 0)
                    fruits.remove(hulu[left]);
                left++;
            }

            maxLen = Math.max(maxLen, right - left + 1);
        }

        System.out.print(maxLen);
    }

    private static void readInput() throws IOException {
        N = init();
        hulu = new int[N];


        st = new StringTokenizer(br.readLine().trim());
        for (int i = 0; i < N; i++) {
            hulu[i] = init();
        }
    }

    private static int init() throws IOException {
        if (st != null && st.hasMoreTokens())
            return Integer.parseInt(st.nextToken());
        return Integer.parseInt(br.readLine().trim());
    }
}
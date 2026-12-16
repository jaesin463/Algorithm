import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class Main {
    static final BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer st;
    static int N;

    public static void main(String[] args) throws IOException {
        readInput();
        System.out.print(getAnswer());
    }

    private static String getAnswer() throws IOException {
        Map<String, Integer> field = new HashMap<>();
        while (N-- > 0) {
            st = new StringTokenizer(br.readLine().trim());
            String fruit = st.nextToken();
            int amount = init();
            field.put(fruit, field.getOrDefault(fruit, 0) + amount);
        }
        for (int i : field.values()) {
            if (i == 5) {
                return "YES";
            }
        }
        return "NO";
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
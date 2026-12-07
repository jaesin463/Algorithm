import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
    private static final BufferedReader br = new BufferedReader((new InputStreamReader(System.in)));
    private static final StringBuilder sb = new StringBuilder();

    public static void main(String[] args) throws IOException {
        int TC = (int) init();
        for (int i = 0; i < TC; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine().trim());
            sb.append(init(st)).append(" ").append(getPeriod(init(st))).append("\n");
        }
        System.out.println(sb);
    }

    static private int getPeriod(long m) {
        if (m == 1) return 1;

        long prev = 0;
        long curr = 1;
        int period = 0;

        while (true) {
            long next = (prev + curr) % m;
            prev = curr;
            curr = next;
            period++;

            if (prev == 0 && curr == 1)
                return period;
        }
    }

    static long init() throws IOException {
        return Long.parseLong(br.readLine().trim());
    }

    static long init(StringTokenizer st) throws IOException {
        return Long.parseLong(st.nextToken());
    }
}

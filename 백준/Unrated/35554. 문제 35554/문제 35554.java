import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class Main {
    static final BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer st;
    static List<Integer> op = new ArrayList<>(2);

    public static void main(String[] args) throws IOException {
        readInput();
        getAnswer();
    }

    private static void getAnswer() {
        if (op.contains(0) && op.contains(1)) {
            System.out.print("SR");
        } else if (op.contains(0) && op.contains(2)) {
            System.out.print("RA");
        } else if (op.contains(1) && op.contains(2)) {
            System.out.print("AS");
        }
    }

    private static void readInput() throws IOException {
        st = new StringTokenizer(br.readLine().trim());
        op.add(init());
        op.add(init());
    }

    private static int init() throws IOException {
        if (st != null && st.hasMoreTokens())
            return Integer.parseInt(st.nextToken());
        return Integer.parseInt(br.readLine().trim());
    }
}
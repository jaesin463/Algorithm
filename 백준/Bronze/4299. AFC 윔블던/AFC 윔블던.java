import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringBuilder sb = new StringBuilder();
    static StringTokenizer st;
    static int x, y;
    static int a, b;

    public static void solution() {
        a = (x + y) / 2;
        b = x - a;

        if ((x + y) % 2 != 0 || x < y)
            System.out.println(-1);
        else
            System.out.print(a + " " + b);
    }

    static void make() throws IOException {
        st = new StringTokenizer(br.readLine());
        x = init(st);
        y = init(st);
    }

    public static void main(String[] args) throws IOException {
        make();
        solution();
    }

    static int init() throws IOException {
        return Integer.parseInt(br.readLine());
    }

    static int init(StringTokenizer st) {
        return Integer.parseInt(st.nextToken());
    }
}
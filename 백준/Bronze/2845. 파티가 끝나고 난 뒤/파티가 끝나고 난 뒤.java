import java.util.*;
import java.io.*;

public class Main {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringBuilder sb = new StringBuilder();
    static StringTokenizer st;

    public static void make() throws IOException {
        st = new StringTokenizer(br.readLine());

        int person = init(st) * init(st);

        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < 5; i++) {
            int num = init(st);
            sb.append(num - person).append(" ");
        }

        System.out.println(sb);
    }

    public static void main(String[] args) throws IOException {
        make();
    }

    static int init() throws IOException {
        return Integer.parseInt(br.readLine());
    }

    static int init(StringTokenizer st) throws IOException {
        return Integer.parseInt(st.nextToken());
    }

}
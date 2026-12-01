import java.util.*;
import java.io.*;

public class Main {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringBuilder sb = new StringBuilder();
    static StringTokenizer st;
    static Set<Integer> A = new HashSet<>();
    static Set<Integer> B = new HashSet<>();

    public static void solution() throws IOException {
        int result = A.size() + B.size();
        System.out.println(result);
    }

    public static void make() throws IOException {
        st = new StringTokenizer(br.readLine());
        int numA = init(st);
        int numB = init(st);

        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < numA; i++) {
            A.add(init(st));
        }

        int num = 0;
        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < numB; i++) {
            num = init(st);
            if (!A.contains(num))
                B.add(num);
            else
                A.remove(num);
        }
    }

    public static void main(String[] args) throws IOException {
        make();
        solution();
    }

    static int init() throws IOException {
        return Integer.parseInt(br.readLine());
    }

    static int init(StringTokenizer st) throws IOException {
        return Integer.parseInt(st.nextToken());
    }

}
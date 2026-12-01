import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

        int T = Integer.parseInt(br.readLine());

        for (int tc = 0; tc < T; tc++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int A = Integer.parseInt(st.nextToken());
            int B = Integer.parseInt(st.nextToken());

            int GCD = GCD(A, B);
            int LCM = A * B / GCD;
            sb.append(LCM).append("\n");
        }

        System.out.print(sb);
    }

    static int GCD(int A, int B) {
        return B != 0 ? GCD(B, A % B) : A;
    }
}
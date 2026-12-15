import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine().trim());
        int m = Integer.parseInt(br.readLine().trim());
        String s = br.readLine().trim();

        int find = 2 * n + 1;
        int len = 0;
        int answer = 0;

        for (int i = 0; i < m; i++) {
            char cur = s.charAt(i);
            char expected = (len % 2 == 0) ? 'I' : 'O';

            if (cur == expected) {
                len++;
                if (len == find) {
                    answer++;
                    len -= 2;
                }
            } else {
                len = (cur == 'I') ? 1 : 0;
            }
        }

        System.out.print(answer);
    }
}

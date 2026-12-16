import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String s = br.readLine().trim();

        int sum = 0;
        int starWeight = 1;

        for (int i = 0; i < s.length(); i++) {
            int weight = (i % 2 == 0) ? 1 : 3;
            char ch = s.charAt(i);

            if (ch == '*') {
                starWeight = weight;
            } else {
                sum += (ch - '0') * weight;
            }
        }

        for (int i = 0; i <= 9; i++) {
            if ((sum + i * starWeight) % 10 == 0) {
                System.out.println(i);
                break;
            }
        }
    }
}
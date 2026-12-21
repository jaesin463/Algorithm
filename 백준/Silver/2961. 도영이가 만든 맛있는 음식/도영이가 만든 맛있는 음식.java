import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    static class Taste {
        int sour, bit;

        Taste(int sour, int bit) {
            this.sour = sour;
            this.bit = bit;
        }
    }

    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer st;
    static int N;
    static Taste[] foods;

    public static void main(String[] args) throws IOException {
        readInput();
        getAnswer();
    }

    private static void getAnswer() {
        int minDiff = Integer.MAX_VALUE;
        int total = 1 << N;

        for (int mask = 1; mask < total; mask++) {
            int curSour = 1;
            int curBit = 0;

            for (int i = 0; i < N; i++) {
                if ((mask & (1 << i)) != 0) {
                    curSour *= foods[i].sour;
                    curBit += foods[i].bit;
                }
            }

            minDiff = Math.min(minDiff, Math.abs(curSour - curBit));
        }
        System.out.print(minDiff);
    }

    private static void readInput() throws IOException {
        N = init();
        foods = new Taste[N];

        for (int i = 0; i < N; i++) {
            foods[i] = new Taste(init(), init());
        }
    }

    static int init() throws IOException {
        if (st == null || !st.hasMoreTokens()) {
            st = new StringTokenizer(br.readLine());
        }
        return Integer.parseInt(st.nextToken());
    }
}
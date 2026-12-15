import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class Main {
    static final BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer st;
    static int N;
    static int[] honey;
    static int[] prefixSum;

    public static void main(String[] args) throws IOException {
        readInput();
        calculatePrefix();
        getAnswer();
    }

    private static void calculatePrefix() {
        prefixSum = new int[N + 1];

        prefixSum[1] = honey[1];
        for (int i = 2; i < N + 1; i++) {
            prefixSum[i] = prefixSum[i - 1] + honey[i];
        }
    }

    private static void getAnswer() {
        int max = 0;
        for (int i = 2; i < N; i++) {
            // Structure 1:  Bee1 | Bee2 | Pot
            max = Math.max(max, harvestHoney(1, i, N));
            // Structure 2:  Bee1 | Pot | Bee2
            max = Math.max(max, harvestHoney(1, N, i));
            // Structure 3: Pot | Bee1 | Bee2
            max = Math.max(max, harvestHoney(i, N, 1));
        }
        System.out.print(max);
    }

    private static int harvestHoney(int bee1, int bee2, int pot) {
        int amount = 0;

        if (bee1 < pot) {
            amount += prefixSum[pot] - prefixSum[bee1];
            // Structure 1:  Bee1 | Bee2 | Pot
            if (bee2 < pot) {
                amount += prefixSum[pot] - prefixSum[bee2];
                amount -= honey[bee2];
            }
            // Structure 2:  Bee1 | Pot | Bee2
            else {
                amount += prefixSum[bee2 - 1] - prefixSum[pot - 1];
            }
        }
        // Structure 3: Pot | Bee1 | Bee2
        else {
            amount += prefixSum[bee1 - 1] - prefixSum[pot - 1];
            amount += prefixSum[bee2 - 1] - prefixSum[pot - 1];
            amount -= honey[bee1];
        }

        return amount;
    }

    private static void readInput() throws IOException {
        N = init();

        st = new StringTokenizer(br.readLine().trim());

        honey = new int[N + 1];
        for (int i = 1; i < N + 1; i++) {
            honey[i] = init();
        }
    }

    private static int init() throws IOException {
        if (st != null && st.hasMoreTokens())
            return Integer.parseInt(st.nextToken());
        return Integer.parseInt(br.readLine().trim());
    }
}
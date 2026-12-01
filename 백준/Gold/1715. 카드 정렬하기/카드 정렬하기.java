import java.awt.*;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class Main {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringBuilder sb = new StringBuilder();
    static StringTokenizer st;
    static long N;
    static PriorityQueue<Long> card = new PriorityQueue<>();

    static void solution() throws IOException {
        long cnt = 0;
        while (card.size() > 1) {
            long card1 = card.poll();
            long card2 = card.poll();

            cnt += card1 + card2;
            card.offer(card1 + card2);
        }
        System.out.println(cnt);
    }

    static void make() throws IOException {
        N = init();

        for (int i = 0; i < N; i++) {
            card.offer(init());
        }
    }

    public static void main(String[] args) throws IOException {
        make();
        solution();
    }

    static Long init() throws IOException {
        return Long.parseLong(br.readLine());
    }

    static int init(StringTokenizer st) throws IOException {
        return Integer.parseInt(st.nextToken());
    }

}
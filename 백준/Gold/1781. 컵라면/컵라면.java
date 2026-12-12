import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class Main {
    static class Problem implements Comparable<Problem> {
        int deadline;
        int cup;

        Problem(int deadline, int cup) {
            this.deadline = deadline;
            this.cup = cup;
        }

        @Override
        public int compareTo(Problem o) {
            if (this.deadline == o.deadline)
                return Integer.compare(o.cup, this.cup);
            else
                return Integer.compare(this.deadline, o.deadline);
        }
    }

    static final BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer st;
    static List<Problem> problems = new ArrayList<>();
    static int N;

    public static void main(String[] args) throws IOException {
        readInput();
        getAnswer();
    }

    private static void getAnswer() {
        Collections.sort(problems);

        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        for (Problem p : problems) {
            minHeap.offer(p.cup);
            if (minHeap.size() > p.deadline) {
                minHeap.poll();
            }
        }

        long answer = 0;
        while (!minHeap.isEmpty()) {
            answer += minHeap.poll();
        }

        System.out.print(answer);
    }

    private static void readInput() throws IOException {
        N = init();

        for (int i = 1; i < N + 1; i++) {
            st = new StringTokenizer(br.readLine().trim());
            int deadline = init();
            int cup = init();
            problems.add(new Problem(deadline, cup));
        }
    }

    private static int init() throws IOException {
        if (st != null && st.hasMoreTokens())
            return Integer.parseInt(st.nextToken());
        return Integer.parseInt(br.readLine().trim());
    }
}
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.PriorityQueue;
import java.util.StringTokenizer;

public class Main {
	static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
	static StringTokenizer st;
	static int N;
	static lecture[] lectures;
	static PriorityQueue<Integer> pq = new PriorityQueue<>();

	static void solution() {
		Arrays.sort(lectures);

		pq.add(lectures[0].t);

		for (int i = 1; i < N; i++) {
			if (pq.peek() > lectures[i].s) {
				pq.add(lectures[i].t);
			} else {
				pq.poll();
				pq.add(lectures[i].t);
			}
		}

		System.out.println(pq.size());
	}

	static void make() throws IOException {
		N = init();

		lectures = new lecture[N];

		for (int i = 0; i < N; i++) {
			st = new StringTokenizer(br.readLine());
			lectures[i] = new lecture(init(st), init(st));
		}
	}

	static class lecture implements Comparable<lecture> {
		int s, t;

		public lecture(int s, int t) {
			this.s = s;
			this.t = t;
		}

		@Override
		public int compareTo(lecture o) {
			if (this.s == o.s)
				return this.t - o.t;
			return this.s - o.s;
		}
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

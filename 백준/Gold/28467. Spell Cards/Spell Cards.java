import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Main {
	static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
	static BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
	static StringTokenizer st;
	static int N;
	static int[][] max;
	static long[][] dp;

	static long recur(int p, int q) {
		if (p == q)
			return 0;

		long temp = dp[p][q];
		if (temp == Long.MAX_VALUE) {
			for (int i = p; i < q; i++) {
				temp = Math.min(temp, recur(p, i) + recur(i + 1, q) + max[p][i] + max[i + 1][q]);
			}
			dp[p][q] = temp;
		}

		return temp;
	}

	static void solution() {
		System.out.println(recur(0, N - 1));
	}

	static void make() throws IOException {
		N = init();
		max = new int[N][N];
		dp = new long[N][N];

		st = new StringTokenizer(br.readLine());
		for (int i = 0; i < N; i++) {
			max[i][i] = init(st);
		}

		for (int i = 0; i < N; i++) {
			for (int j = i + 1; j < N; j++) {
				max[i][j] = Math.max(max[i][j - 1], max[j][j]);
			}
		}

		for (int i = 0; i < N; i++) {
			Arrays.fill(dp[i], Long.MAX_VALUE);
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
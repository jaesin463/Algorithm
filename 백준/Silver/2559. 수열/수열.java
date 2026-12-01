import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
	static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
	static StringTokenizer st;
	static int N, K;
	static int[] arr;
	static int sum = 0;

	public static void solution() {
		int max = 0;

		for (int i = 0; i < K; i++) {
			sum += arr[i];
		}

		max = sum;

		for (int i = K; i < N; i++) {
			sum -= arr[i - K];
			sum += arr[i];

			max = Math.max(sum, max);
		}

		
		System.out.println(max);
	}

	public static void make() throws IOException {
		st = new StringTokenizer(br.readLine());
		N = init(st);
		K = init(st);

		arr = new int[N];

		st = new StringTokenizer(br.readLine());
		for (int i = 0; i < N; i++) {
			arr[i] = init(st);
		}

	}

	public static void main(String[] args) throws IOException {
		make();
		solution();
	}

	public static int init() throws IOException {
		return Integer.parseInt(br.readLine());
	}

	public static int init(StringTokenizer st) {
		return Integer.parseInt(st.nextToken());
	}
}

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Main {
	static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
	static StringBuilder sb = new StringBuilder();
	static StringTokenizer st;
	static int N;
	static int[] num;

	static void solution() throws IOException {
	}

	static void make() throws IOException {
		N = 5;
		num = new int[N];
		int sum = 0;
		for (int i = 0; i < N; i++) {
			num[i] = init(br.readLine());
			sum += num[i];
		}
		Arrays.sort(num);

		System.out.println(sum / 5);
		System.out.println(num[2]);

	}

	public static void main(String[] args) throws IOException {
		make();
		solution();
	}

	static int init(String str) {
		return Integer.parseInt(str);
	}
}
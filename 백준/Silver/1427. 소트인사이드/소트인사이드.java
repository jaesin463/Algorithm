import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Main {
	static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
	static StringBuilder sb = new StringBuilder();
	static StringTokenizer st;
	static int N, K;
	static int[] num;

	static void solution() throws IOException {
	}

	static void make() throws IOException {
		char[] temp = br.readLine().toCharArray();
		N = temp.length;
//		K = init(st.nextToken());
		num = new int[N];
		for (int i = 0; i < N; i++) {
			num[i] = temp[i] - '0';
		}
		Arrays.sort(num);
		for(int i = N - 1; i >= 0; i--) {
			System.out.print(num[i]);
		}
	}

	public static void main(String[] args) throws IOException {
		make();
		solution();
	}

	static int init(String str) {
		return Integer.parseInt(str);
	}
}
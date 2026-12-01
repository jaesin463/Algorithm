import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
	static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
	static StringBuilder sb = new StringBuilder();
	static StringTokenizer st;
	static long[] dp = new long[101];

	static int findMin(int num) {
		return 1;
	}

	static void findMax(int num) {
		// num이 홀수 일 때, 7을 하나 만들고 나머지는 1
		if (num % 2 == 1) {
			sb.append("7");
			num -= 3;
		}

		while (num != 0) {
			sb.append("1");
			num -= 2;
		}
		sb.append("\n");
	}

	static void solution(int num) {
		sb.append(dp[num]).append(" ");
		findMax(num);
		
	}

	static void makeDP() throws IOException {
		dp[0] = Long.MAX_VALUE;
		dp[1] = Long.MAX_VALUE;
		dp[2] = 1;
		dp[3] = 7;
		dp[4] = 4;
		dp[5] = 2;
		dp[6] = 6;
		dp[7] = 8;
		dp[8] = 10;
		String add[] = { "1", "7", "4", "2", "0", "8" };
		for (int i = 9; i < 101; i++) {
			dp[i] = Long.MAX_VALUE;
			for (int j = 2; j < 8; j++) {
				String str = dp[i - j] + add[j - 2];
				dp[i] = Math.min(dp[i], Long.parseLong(str));
			}
		}
	}

	public static void main(String[] args) throws IOException {
		int T = init();
		makeDP();
		while (T-- > 0) {
			solution(init());
		}
		System.out.println(sb.toString());
	}

	static int init() throws IOException {
		return Integer.parseInt(br.readLine());
	}

	static int init(StringTokenizer st) {
		return Integer.parseInt(st.nextToken());
	}
}

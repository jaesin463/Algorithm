import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.math.BigInteger;
import java.util.StringTokenizer;

public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st;

		long N = init(br.readLine());

		for (long i = N - 1; i >= 2; i--) {
			N = N * i;
		}
		if(N == 0) N = 1;
		System.out.println(N);
	}

	static int init(String str) {
		return Integer.parseInt(str);
	}
}

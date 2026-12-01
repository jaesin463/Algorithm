import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
	static StringTokenizer st;

	public static void main(String[] args) throws NumberFormatException, IOException {
		
		int N = init(br.readLine());
		long[][] point = new long[N + 1][2];

		for (int n = 0; n < N; n++) {
			st = new StringTokenizer(br.readLine());
			point[n][0] = Long.parseLong(st.nextToken());
			point[n][1] = Long.parseLong(st.nextToken());
		}
		point[N] = point[0].clone();

		long sum1 = 0L;
		long sum2 = 0L;

		for (int n = 0; n < N; n++) {
			sum1 += point[n][0] * point[n + 1][1];
			sum2 += point[n][1] * point[n + 1][0];
		}

		System.out.printf("%.1f", Math.abs(sum1 - sum2) / 2D);
	}
    
    static int init(String str){
        return Integer.parseInt(str);
    }
}
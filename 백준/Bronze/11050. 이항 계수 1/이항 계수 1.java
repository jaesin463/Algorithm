import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());

		int a = Integer.parseInt(st.nextToken());
		int b = Integer.parseInt(st.nextToken());

		int afac = 1;
		int bfac = 1;
		
		for(int i = a; i > a - b; i--) {
			afac *= i;
		}
		
		for(int i = 1; i <= b; i++) {
			bfac *= i;
		}
		
		System.out.println(afac / bfac);
	}
}
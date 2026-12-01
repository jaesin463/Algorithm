import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
	static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
	static StringTokenizer st;
	
	public static void main(String[] args) throws IOException{
		int N = init(br.readLine());
		for(int i = 0; i < N; i++) {
			System.out.println("SciComLove");
		}
	}
	
	static int init(String str) {
		return Integer.parseInt(str);
	}
}

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.math.BigInteger;
import java.util.Scanner;
import java.util.StringTokenizer;

public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		Scanner sc = new Scanner(System.in);
		StringTokenizer st;
		
		int cnt = 0;
		while(sc.hasNext()) {
			sc.nextLine();
			cnt++;
		}
		System.out.println(cnt);
	}

	static int init(String str) {
		return Integer.parseInt(str);
	}
}

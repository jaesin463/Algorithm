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
		int result = 0;
		for(int i = 0; i < 6; i++) {
			result += sc.nextInt() * 5;
		}
		System.out.println(result);
	}

	static int init(String str) {
		return Integer.parseInt(str);
	}
}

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

		int result = 0;
		result += sc.nextInt() * 8;
		result += sc.nextInt() * 3;
		
		System.out.println(result - 28);
	}

	static int init(String str) {
		return Integer.parseInt(str);
	}
}

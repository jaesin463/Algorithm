import java.util.Scanner;

public class Main {
	public static void main(String args[]) throws Exception {
		Scanner sc = new Scanner(System.in);

		String str = sc.next(); // String
		int n = sc.nextInt();

		char c = str.charAt(n-1);

		System.out.println(c);

	}
}

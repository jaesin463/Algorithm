import java.util.Scanner;

public class Main {
	public static void main(String args[]) throws Exception {
		Scanner sc = new Scanner(System.in);

		int test_case = sc.nextInt();
		
		for (int i = 1 ; i <= test_case; i++) {
			String str = sc.next(); // String
			System.out.println(str.charAt(0) + "" + str.charAt(str.length()-1));
		}

	}
}
import java.util.Scanner;

public class Main {
	public static void main(String args[]) throws Exception {
		Scanner sc = new Scanner(System.in);

		int test_case = sc.nextInt();
	
		for(int i = 1; i <= test_case; i++) {
			int time = sc.nextInt();
			String alpha = sc.next();
			for(int num = 0; num < alpha.length(); num++) {
				for(int j = 1; j <= time; j++) {
					System.out.print(alpha.charAt(num));
				}
			}
			System.out.println();
		}
	}
}

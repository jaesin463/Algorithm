import java.util.Scanner;

public class Main {
	public static void main(String args[]) throws Exception {
		Scanner sc = new Scanner(System.in);

		int test_int = sc.nextInt();
		int sum = 0;
		
		String num = sc.next();
		
		for(int i = 0; i < test_int; i++) {
			sum += (num.charAt(i) - '0');
		}
		
		System.out.println(sum);

	}
}

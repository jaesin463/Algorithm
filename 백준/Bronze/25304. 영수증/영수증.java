import java.util.Scanner;

public class Main {
	public static void main(String args[]) throws Exception {
		Scanner sc = new Scanner(System.in);

		int sum = sc.nextInt();
		
		int T = sc.nextInt();
		
				
		for(int i = 1; i <= T; i++) {
			int a = sc.nextInt();
			int b = sc.nextInt();
			sum -= (a * b);
		}
		
		if(sum == 0) {
			System.out.println("Yes");
		}
		else {
			System.out.println("No");
		}
				
	}
}
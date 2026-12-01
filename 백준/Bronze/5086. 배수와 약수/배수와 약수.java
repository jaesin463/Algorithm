import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		int A, B;
		
		while (true) {
			A = in.nextInt();
			B = in.nextInt();
			
			if ( A == 0 && B == 0) break;
						
			if (A < B) {
				System.out.println(B % A == 0 ? "factor" : "neither");
			}else {
				System.out.println(A % B == 0 ? "multiple" : "neither");
			}

		}

	}
}
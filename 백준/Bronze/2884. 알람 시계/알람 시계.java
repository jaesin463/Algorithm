import java.util.Scanner;

public class Main {
	public static void main(String args[]) throws Exception {
		Scanner sc = new Scanner(System.in);

		int H = sc.nextInt();
		int M = sc.nextInt();

		M -= 45;
		
		if(M < 0) {
			H--;
			M = 60 + M;
		}
		
		if(H < 0) {
			H = 24 + H
					;
		}
		
		System.out.println(H + " " + M);
	}
}
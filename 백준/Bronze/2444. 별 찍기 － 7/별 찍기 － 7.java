import java.util.Scanner;

public class Main {
	public static void main(String args[]) throws Exception {
		Scanner in = new Scanner(System.in);
		
		int time = in.nextInt();
		
		for(int i = 1; i <= time; i++) {
			for(int j = time - i; j > 0; j--) {
				System.out.print(" ");
			}
			for(int k = 1; k <= (2 * i) - 1; k++) {
				System.out.print("*");
			}
			System.out.println();
		}
		for(int i = time - 1; i >= 1; i--) {
			for(int j = 0; j < time - i; j++) {
				System.out.print(" ");
			}
			for(int k = (2 * i) - 1; k >= 1; k--) {
				System.out.print("*");
			}
			System.out.println();			
		}
		
	}
}
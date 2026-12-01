import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		int test_case = sc.nextInt();
		int cent;
		int change[] = new int[4];
		
		for(int  i = 1; i <= test_case; i++) {
			cent = sc.nextInt();
			
			change[0] = cent / 25;
			change[1] = (cent%25) / 10;
			change[2] = (cent%25%10) / 5;
			change[3] = (cent%25%10%5) / 1;
			System.out.printf("%d %d %d %d\n", change[0], change[1], change[2], change[3]);
		}
		
		
	}
}
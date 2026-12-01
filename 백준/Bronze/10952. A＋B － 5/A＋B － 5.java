import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		boolean end = false;

		while(end!=true) {
			int a = sc.nextInt();
			int b = sc.nextInt();
			
			if(a == 0 && b == 0) {
				end = true;
				break;
			}
			
			System.out.println(a + b);
			
		}
	}
}
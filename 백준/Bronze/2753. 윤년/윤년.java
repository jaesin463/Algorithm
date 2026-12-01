import java.util.Scanner;

public class Main {
	public static void main(String args[]) throws Exception {
		Scanner sc = new Scanner(System.in);

		int a = sc.nextInt();
		int year = 0; 

		if(a % 4 == 0) {
			year = 1;
		}
		
		if(a % 100 == 0 && a % 400 != 0) {
			year = 0;
		}
		
		System.out.println(year);
		
	}
}
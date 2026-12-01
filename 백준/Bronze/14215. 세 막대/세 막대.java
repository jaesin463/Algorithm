import java.util.Scanner;

public class Main {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		int max;

		int line1 = sc.nextInt();
		int line2 = sc.nextInt();
		int line3 = sc.nextInt();

		max = Math.max(Math.max(line1, line2), line3);
			
		if(line1 + line2 + line3 - max > max) System.out.println(line1 + line2 + line3);
		else System.out.println((line1 + line2 + line3 - max) * 2 - 1);

	}
}

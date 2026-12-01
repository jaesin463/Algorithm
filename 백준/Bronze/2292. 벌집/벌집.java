import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);

		int i = in.nextInt();
		int j = 1;
		int count = 0;
		
		while(true) {
			j = j + 6 * count;
			if(j >= i) {
				count++;
				break;
			}
			count++;
		}
		
		System.out.println(count);
		
	}
}
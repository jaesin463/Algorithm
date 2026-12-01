import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);

		int i = in.nextInt();
		int j = 2;
		
		
		for(int k= 0; k < i; k++) {
			j = 2*j -1;
		}
		System.out.println(j*j);
	}
}
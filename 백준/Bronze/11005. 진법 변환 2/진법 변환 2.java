import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);

		int N = in.nextInt();
		int B = in.nextInt();
		
		int num = N;
		int mod = 0;
		String word = "";
		
		while(num > 0) {
			mod = num % B;
			num /= B;
			
			if(mod >= 10) mod += 55;
			else mod += 48;
			
			word = (char)mod + word;
		}
		
		System.out.print(word);
			
	}
}
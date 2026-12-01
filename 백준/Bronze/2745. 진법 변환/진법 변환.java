import java.io.IOException;
import java.util.Scanner;

public class Main {
	public static void main(String[] args) throws IOException {
		
		Scanner in = new Scanner(System.in);
		
		String word = in.next();
		int num = in.nextInt();
		int temp;
		int sum = 0;
		
		for(int i = 0; i < word.length(); i++) {
			temp =(int)word.charAt(i);
			if(temp > 64) {
				sum += (temp - 55) * Math.pow(num, (word.length() - i -1));
			}else if(temp < 58) {
				sum += (temp - 48) * Math.pow(num, (word.length() - i -1));
			}
		}
		System.out.print(sum);
	}
}
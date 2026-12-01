import java.util.Scanner;

public class Main {
	public static void main(String args[]) throws Exception {
		Scanner sc = new Scanner(System.in);

		String alpha = sc.next();
		int num;
		
		for(int i = 0; i < 26; i++) {
			num = 0;
			for(; num < alpha.length(); num++) {
				if(alpha.charAt(num) == 97 + i) {
					System.out.print(num + " ");
					break;
				}
			if(num == alpha.length()-1) {System.out.print("-1 ");}
				
			}
		}
				
		

	}
}

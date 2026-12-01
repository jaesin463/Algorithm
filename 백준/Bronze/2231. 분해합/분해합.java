import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		String N = sc.next();
		boolean tf = false;		
		int sum = 0;
		
		for(int i = 1; i < Integer.parseInt(N); i++ ) {
			String temp = String.valueOf(i);
			sum = 0;
			
			for(int j = 0; j < temp.length(); j++) {
				sum += (int)temp.charAt(j) -48;
			}
			sum += i;
						
			if(N.equals(String.valueOf(sum))) {
				System.out.print(i);
				tf = true;
				break;
			}
			
		}
		
		if(tf == false) System.out.print(0);
		
		
		
		
	}
}
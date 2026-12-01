import java.util.Scanner;

public class Main {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		int test_case = sc.nextInt();
		
		for(int t = 1; t <= test_case; t++) {
		
		int temp = 0;
		int sum = 0;
		int count = 1;
		
		String str = sc.next();
		
		for(int i = 0; i < str.length(); i++) {
			if(str.charAt(i) == 'O') {
				temp += count++;
			}
			else {
				sum += temp;
				temp = 0;
				count = 1;
			}
		}
		
		if(temp != 0) sum += temp;
		
		System.out.println(sum);
		}
	}
}

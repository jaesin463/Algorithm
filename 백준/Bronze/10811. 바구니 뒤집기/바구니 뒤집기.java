import java.util.Scanner;

public class Main {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		
		int num[] = new int[sc.nextInt()];
		int test_case = sc.nextInt();
		
		for(int i = 0; i < num.length; i++) {
			num[i] = i + 1;
		}
		
		for(int i = 1; i <= test_case ; i++) {
			int a = sc.nextInt() - 1;
			int b = sc.nextInt() - 1;
			
			for(; a <= b; a++, b--) {
				int wa = num[a];
				num[a] = num[b];
				num[b] = wa;
			}
			
		}
		
		for(int i = 0; i < num.length; i++) {
			System.out.print(num[i] + " ");
		}
		
	}

}
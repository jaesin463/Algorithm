import java.util.Scanner;

public class Main {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		
		int num[] = new int[10];
		int count = 0;
		int test[] = new int[42];
		
		for(int i = 0; i < 42; i++) {
			test[i] = i;
		}
				
		for (int i = 0; i < 10; i++) {
			int inout = sc.nextInt();
			num[i] = inout % 42;
			test[num[i]] = 50;
		}
		
		for(int i = 0; i < 42; i++) {
			if(test[i] == 50) {count++;}
		}
		
		System.out.println(count);
		
	}

}
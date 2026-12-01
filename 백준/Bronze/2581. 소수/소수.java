import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		int start = in.nextInt();
		int end = in.nextInt();
		
		int Min = end;
		int count = 0;
		int sum = 0;
		
		for(int i = start; i <= end; i++) {
						
			if(i == 1) continue;
			else if(i == 2) {sum = Min = 2; count++; continue;}
			
			for(int j = 2; j <= i - 1; j++) {
				if (i % j == 0) break;
				if (j == i - 1) {
					if(Min == end) Min = i;
					sum += i;
					count++;
				}
			}
		}
		
		System.out.printf(count == 0 ? "-1" : "%d\n%d", sum, Min);
	}
}
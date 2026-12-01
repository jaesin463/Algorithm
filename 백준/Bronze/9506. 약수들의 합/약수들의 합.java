import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		int sum, index;
		int[] array;
		
		while(true) {
			int A = in.nextInt();
			
			if(A == -1) break;
			
			array =new int[A];
			
			index = sum = 0;
								
			for(int i = 1; i <= A - 1; i++) {
				if(A % i == 0) {
					sum += i;
					array[index++] = i;
				}
			}
			
			if(sum == A) {
				System.out.printf("%d =", A);
				for(int j = 0; j < index; j++) {
					System.out.printf(" %d", array[j]);
					System.out.print( j == index-1 ? "" : " +");
				}
			}else System.out.printf("%d is NOT perfect.", A);
		
			System.out.println();
		}
		
	}
}
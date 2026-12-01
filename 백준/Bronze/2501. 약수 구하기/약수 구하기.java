import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		int A = in.nextInt();
		int index = 0;
		int array[] = new int[A];
		
		for(int i = 1; i <= A; i++) {
			if(A % i == 0) array[index++] = i;
		}
		
		int B = in.nextInt();
		
		System.out.print(array[B - 1]);
	}
}
import java.io.IOException;
import java.util.Scanner;

public class Main {
	public static void main(String[] args) throws IOException {
		
		Scanner sc = new Scanner(System.in);
				
		int N = sc.nextInt();
		int M = sc.nextInt();
		
		int array[] = new int[N];
		
		for(int f = 0; f < M; f++) {
			int St_basket = sc.nextInt();
			int End_basket = sc.nextInt();
			int in_basket = sc.nextInt();
			
			for(; St_basket <= End_basket; St_basket++) {
				array[St_basket-1] = in_basket;
			}			
		}
		
		for(int c = 0; c < N; c++) {
			System.out.print(array[c]+ " ");
		}
		
	}
}
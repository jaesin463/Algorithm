import java.io.IOException;
import java.util.Scanner;

public class Main {
	public static void main(String[] args) throws IOException {
		
		Scanner sc = new Scanner(System.in);
				
		int N = sc.nextInt();
		int M = sc.nextInt();
		
		int array[] = new int[N];
		
		for(int i = 0; i < N; i++) {
			array[i] = i + 1;
		}
		
		for(int f = 0; f < M; f++) {
			int St_basket = sc.nextInt();
			int End_basket = sc.nextInt();
			int Save_basket = 0;
			
			Save_basket = array[St_basket-1];
			array[St_basket-1] = array[End_basket-1];
			array[End_basket-1] = Save_basket;
		}
		
		for(int c = 0; c < N; c++) {
			System.out.print(array[c]+ " ");
		}
		
		
	}
}
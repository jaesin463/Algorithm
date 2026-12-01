import java.util.Scanner;

public class Main {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		
		int chess[] = {1, 1, 2, 2, 2, 8};
		
		int h_chess[] = new int[6];
		
		for(int i = 0; i < h_chess.length; i++) {
			h_chess[i] = sc.nextInt();
			chess[i] = chess[i] - h_chess[i];			
		}
		
		for(int i = 0; i < chess.length; i++) {
			System.out.print(chess[i] + " ");
		}
		
	}

}

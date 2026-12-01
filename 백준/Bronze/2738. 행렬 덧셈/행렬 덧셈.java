import java.util.Scanner;

public class Main {
	public static void main(String args[]) throws Exception {
		Scanner in = new Scanner(System.in);

		int N = in.nextInt();
		int M = in.nextInt();
		
		int arr[][] = new int[N][M];
		
		for (int i = 0; i < M; i++) {
			for (int j = 0; j < N; j++) {
				arr[j][i] = in.nextInt();
			}
		}
		
		for (int i = 0; i < M; i++) {
			for (int j = 0; j < N; j++) {
				arr[j][i] += in.nextInt();
			}
		}

		for (int i = 0; i < M; i++) {
			for (int j = 0; j < N; j++) {
				if(j == N - 1) System.out.print(arr[j][i]);
				else System.out.print(arr[j][i] + " ");
			}
			if(i < M -1) System.out.println();
		}
	}
}
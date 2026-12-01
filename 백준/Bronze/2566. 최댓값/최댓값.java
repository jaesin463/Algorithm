import java.util.Scanner;

public class Main {
	public static void main(String args[]) throws Exception {
		Scanner in = new Scanner(System.in);
		
		int arr[][] = new int[9][9];
		int max = 0;
		int maxarr[] = {1, 1};
		
		
		for (int row = 0; row < 9; row++) {
			for (int col = 0; col < 9; col++) {
				arr[row][col] = in.nextInt();
				if(arr[row][col] > max) {
					max = arr[row][col];
					maxarr[0] = row + 1;
					maxarr[1] = col + 1;
				}
			}
		}
		
		System.out.println(max);
		System.out.print(maxarr[0] + " " + maxarr[1]);

	}
}
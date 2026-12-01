import java.util.Scanner;

public class Main {
	public static void main(String args[]) throws Exception {
		Scanner in = new Scanner(System.in);

		char arr[][] = new char[5][15];
		String row_str;

		for (int row = 0; row < 5; row++) {
			
			row_str = in.next();
			
			for (int col = 0; col < row_str.length(); col++) {
				arr[row][col] = row_str.charAt(col);
			}

			if (row_str.length() != 15) {
				for (int nu = row_str.length(); nu < 15; nu++) {
					arr[row][nu] = '*';
				}
			}
		}

		for (int col = 0; col < 15; col++) {
			for (int row = 0; row < 5; row++) {
				if (arr[row][col] == '*') {
					continue;
				} else
					System.out.print(arr[row][col]);
			}
		}

	}
}
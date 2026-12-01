import java.util.Scanner;

public class Main {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		int pre = sc.nextInt();
		boolean tf = true;

		if (pre == 1) {

			for (int i = 2; i <= 8; i++) {
				if (sc.nextInt() != i) {
					System.out.print("mixed");
					tf = false;
					break;
				}
			}

			if (tf == true)
				System.out.print("ascending");
		} else if (pre == 8) {

			for (int i = 7; i >= 1; i--) {
				if (sc.nextInt() != i) {
					System.out.print("mixed");
					tf = false;
					break;
				}
			}

			if (tf == true)
				System.out.print("descending");
		} else
			System.out.print("mixed");

	}
}

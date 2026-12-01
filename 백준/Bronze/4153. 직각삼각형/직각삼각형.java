import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		double line1;
		double line2;
		double line3;

		while (true) {
			line3 = sc.nextInt();
			line1 = sc.nextInt();
			line2 = sc.nextInt();

			if (line1 == line2 && line2 == line3 && line1 == 0)
				break;

			if (Math.pow(line1, 2) == Math.pow(line2, 2) + Math.pow(line3, 2)) {
				System.out.println("right");
			} else if (Math.pow(line2, 2) == Math.pow(line1, 2) + Math.pow(line3, 2)) {
				System.out.println("right");
			} else if (Math.pow(line3, 2) == Math.pow(line1, 2) + Math.pow(line2, 2)) {
				System.out.println("right");
			} else
				System.out.println("wrong");

		}
	}
}

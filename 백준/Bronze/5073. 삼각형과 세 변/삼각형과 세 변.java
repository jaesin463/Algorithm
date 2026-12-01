import java.util.Scanner;

public class Main {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		int max;
		
		while (true) {

			int line1 = sc.nextInt();
			int line2 = sc.nextInt();
			int line3 = sc.nextInt();

			if (line1 == 0 || line2 == 0 || line3 == 0) {
				break;
			}
			
			max = Math.max(Math.max(line1, line2), line3);
			
			if(max == line1) {
				if(max >= line2 + line3) {
					System.out.println("Invalid");
					continue;
				}
			}else if (max == line2) {
				if(max >= line1 + line3) {
					System.out.println("Invalid");
					continue;
				}
			}else if (max == line3) {
				if(max >= line1 + line2) {
					System.out.println("Invalid");
					continue;
				}
			}
			
			if (line1 == line2 && line2 == line3)
				System.out.println("Equilateral");
			else if (line1 != line2 && line2 != line3 && line3 != line1)
				System.out.println("Scalene");
			else if (line1 == line2 || line1 == line3 || line2 == line3)
				System.out.println("Isosceles");

		}
	}
}

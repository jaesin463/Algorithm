import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		int angle1 = sc.nextInt();
		int angle2 = sc.nextInt();
		int angle3 = sc.nextInt();
		
		int sum = angle1 + angle2 + angle3;
		
		if(angle1 == angle2 && angle2 == angle3 && angle1 == 60) System.out.print("Equilateral");
		else if(sum == 180 && (angle1 == angle2 || angle2 == angle3 || angle1 == angle3)) {
			System.out.print("Isosceles");
		}else if(sum != 180) System.out.print("Error");
		else System.out.print("Scalene");
			
	}
}

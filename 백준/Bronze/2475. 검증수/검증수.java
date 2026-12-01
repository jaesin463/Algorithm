import java.util.Scanner;

public class Main {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		
		double[] arr = new double[5];
		int sum = 0;
		
		for(int i = 0; i < 5; i++) {
			arr[i] = sc.nextInt();
			sum += Math.pow(arr[i], 2);
		}
		
		System.out.print(sum % 10);
		
		
	}
}

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		
		double num[] = new double[sc.nextInt()];
		double sum = 0;
		double max = 0;
		
		for(int i = 0; i < num.length; i++) {
			num[i] = sc.nextInt();
			if (num[i] > max) {max = num[i];}
		}
		
		for(int i = 0; i < num.length; i++) {
			sum += num[i]/max*100;
		}
		
		System.out.print(sum / num.length);		
	}

}

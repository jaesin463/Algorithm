import java.io.IOException;
import java.util.Scanner;

public class Main {
	public static void main(String[] args) throws IOException {
		
		Scanner sc = new Scanner(System.in);
				
		int array_num = sc.nextInt();
		
		int min = 0;
		int max = 0;
			
		int array[] = new int[array_num];
		
		array[0] = sc.nextInt();
		max = min = array[0];
		
		for(int i = 1; i < array_num; i++) {
			array[i] = sc.nextInt();
			if(array[i] < min) {min = array[i];}
			if(array[i] > max) {max = array[i];}
		}
		
		System.out.println(min + " " + max);
		
	}
}

import java.io.IOException;
import java.util.Scanner;

public class Main {
	public static void main(String[] args) throws IOException {
		
		Scanner sc = new Scanner(System.in);
				
		int array_num = 9;
		
		int max = 0;
		int num = 0;
			
		int array[] = new int[array_num];
		
		for(int i = 0; i < array_num; i++) {
			array[i] = sc.nextInt();
			if(array[i] > max) {max = array[i]; num = i + 1;}
		}
		
		System.out.println(max + "\n" + num);
		
	}
}
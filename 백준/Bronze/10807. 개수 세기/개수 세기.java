import java.io.IOException;
import java.util.Scanner;

public class Main {
	public static void main(String[] args) throws IOException {
		
		Scanner sc = new Scanner(System.in);
				
		int array_num = sc.nextInt();
		int count = 0;
		
		int array[] = new int[array_num];
		
		for(int i = 0; i < array_num; i++) {
			array[i] = sc.nextInt();
		}
		
		int find = sc.nextInt();
		
		for(int i = 0; i < array_num; i++) {
			if(array[i] == find) {count++;}
		}
		
		System.out.println(count);
	}
}

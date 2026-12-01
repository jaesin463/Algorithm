import java.util.Scanner;

public class Main {

	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		
		int[] x = new int[3];
		int[] y = new int[3];
		
		int x1 = x[0] = sc.nextInt();
		int y1 = y[0] = sc.nextInt();
		
		int x2 = 0;
		int y2 = 0;
		
		boolean x1tf = false;
		boolean y1tf = false;
		
		for(int i = 1; i < 3; i++) {
			x[i] = sc.nextInt();
			if(x[i] != x1) { 
				x2 = x[i];
			}else {x1tf = true;} 	
			
			y[i] = sc.nextInt();
			if(y[i] != y1) {
				y2 = y[i];
			}else {y1tf = true;}
		}
		
		System.out.print(x1tf ? x2 : x1);
		System.out.print(" ");
		System.out.print(y1tf ? y2 : y1);
	}
}
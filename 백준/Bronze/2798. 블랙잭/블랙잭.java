import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int num = sc.nextInt();
		
		int M = sc.nextInt();
		
		int Min = 300000;
		
		int[] cardarr = new int[num];
		
		for(int i = 0; i < num; i++) {
			cardarr[i] = sc.nextInt();
		}
		
		for(int  i = 0; i <= cardarr.length - 3; i++) {
			for(int j = i + 1; j <= cardarr.length - 2; j++) {
				for(int k = j + 1; k <= cardarr.length - 1; k++) {
					if(Min > M - (cardarr[i] + cardarr[j] + cardarr[k]) && 0 <= M - (cardarr[i] + cardarr[j] + cardarr[k])) {
						Min = M - (cardarr[i] + cardarr[j] + cardarr[k]);
					}	
				}
			}
		}
		
		System.out.print((M - Min));
				
	}
}
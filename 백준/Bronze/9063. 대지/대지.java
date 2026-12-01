import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		int node = sc.nextInt();
		
		int Minx, Miny;
		int Maxx, Maxy;
		int prex, prey;
		
		Minx = Maxx = sc.nextInt();
		Miny = Maxy = sc.nextInt();
		
		for(int i = 1; i < node; i++) {
			prex = sc.nextInt();
			Minx = Math.min(Minx, prex);
			Maxx = Math.max(Maxx, prex);
			
			prey = sc.nextInt();
			Miny = Math.min(Miny, prey);
			Maxy = Math.max(Maxy, prey);
		}
		
		System.out.print((Maxx - Minx) * (Maxy - Miny));
			
		sc.close();
	}
}

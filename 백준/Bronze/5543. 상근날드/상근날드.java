import java.util.Scanner;
public class Main {
	public static void main(String args[]) throws Exception {
		Scanner sc = new Scanner(System.in);
		int ham = Integer.MAX_VALUE;
        for(int i = 0; i < 3; i++){
            ham = Math.min(ham, sc.nextInt());
        }
        int drink = Integer.MAX_VALUE;
        for(int i = 0; i < 2; i++){
            drink = Math.min(drink, sc.nextInt());
        }
		
		System.out.println(ham + drink - 50);
	}
}

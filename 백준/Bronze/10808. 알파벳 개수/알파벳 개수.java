import java.util.Scanner;
public class Main {
	public static void main(String args[]) throws Exception {
		Scanner sc = new Scanner(System.in);
		int[] alpha = new int[26];
		String a = sc.next();
		for(int i = 0; i < a.length(); i++){
            alpha[a.charAt(i) - 'a']++;            
        }
        for(int i = 0; i < 26; i++){
            System.out.print(alpha[i] + " ");
        }
	}
}

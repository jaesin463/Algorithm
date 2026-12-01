import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		String[][] chess = new String[8][];
		
		for(int i = 0; i < 8; i++) {
			String str = br.readLine();
			chess[i] = str.split("");
		}
		
		int cnt = 0;
		//짝수 행		
		for(int i = 0; i < 8; i+=2) {
			for(int j = 0; j < 8; j+=2) {
				if(chess[i][j].equals("F")) {
					cnt++;
				}
			}
		}
		//홀수 행
		for(int i = 1; i < 8; i+=2) {
			for(int j = 1; j < 8; j+=2) {
				if(chess[i][j].equals("F")) {
					cnt++;
				}
			}
		}
		System.out.print(cnt);
		
	}
}
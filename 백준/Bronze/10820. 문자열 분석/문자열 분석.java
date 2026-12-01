import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

		String str;
		while ((str = br.readLine()) != null) {
			int up = 0;
			int low = 0;
			int num = 0;
			int space = 0;
			for (int i = 0; i < str.length(); i++) {
				if (str.charAt(i) >= 97)
					low++;
				else if (str.charAt(i) >= 65)
					up++;
				else if (str.charAt(i) >= 48)
					num++;
				else
					space++;
			}

			System.out.printf("%d %d %d %d", low, up, num, space);
			System.out.println();
		}
	}
}
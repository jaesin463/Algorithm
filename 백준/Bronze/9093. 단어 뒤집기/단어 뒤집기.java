import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {

	public static String reverseStr(String rev) {
		String result = "";
		char temp = ' ';
		if(rev.length() == 1) return rev;
		else {
			for(int i = rev.length()-1; i >= 0; i--) {
				temp = rev.charAt(i);
				result = result.concat(String.valueOf(temp));
			}
		}
		
		return result; 
	}
		
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		int test_case = Integer.parseInt(br.readLine());
					
		for (int i = 1; i <= test_case; i++) {
			
			String[] str = new String[1000];
			StringTokenizer st = new StringTokenizer(br.readLine());
			if(st.countTokens() == 0) continue;
			int count = st.countTokens();
			for(int j = 0; j < count; j++) {
				str[j] = reverseStr(st.nextToken());
			}
			
						
			for(int j = 0; j < count - 1; j++) {
				System.out.print(str[j] + " ");
			}
						
			System.out.println(str[count-1]);
		}
	}
}
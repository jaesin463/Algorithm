import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
	public static void main(String args[]) throws Exception {

		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine(), " ");
		
		
		int Up = Integer.parseInt(st.nextToken());
		int Down = Integer.parseInt(st.nextToken());
		int Length = Integer.parseInt(st.nextToken());
		
		int day = 0;
		
		day = (Length - Down) / (Up - Down);
		
		if((Length - Down) % (Up - Down) > 0) day++;
		
		System.out.println(day);

	}
}
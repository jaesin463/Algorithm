import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st;

		st = new StringTokenizer(br.readLine());
        int solve = init(st.nextToken());
        int union = init(st.nextToken());
        int level = init(st.nextToken());
        
        if(solve >= 1000){
            if(union >= 8000 || level >= 260){
                System.out.print("Very Good");
            } else {
                System.out.print("Good");
            }
        } else {
            System.out.print("Bad");
        }
	}

	static int init(String str) {
		return Integer.parseInt(str);
	}
}
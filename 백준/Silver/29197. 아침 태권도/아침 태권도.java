import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashSet;
import java.util.StringTokenizer;

public class Main {
	public static void main(String[] args) throws IOException{
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		HashSet<Double> one = new HashSet<>(); 
		HashSet<Double> two = new HashSet<>(); 
		HashSet<Double> three = new HashSet<>(); 
		HashSet<Double> four = new HashSet<>();
		HashSet<Double> hori = new HashSet<>();

		StringTokenizer st;
		
		int N = init(br.readLine());
		for(int i = 0 ; i < N; i++) {
			st = new StringTokenizer(br.readLine());
			double x = init(st.nextToken());
			double y = init(st.nextToken());
			if(x > 0 && y > 0) {
				one.add(y/x);
			}
			else if(x < 0 && y > 0) {
				two.add(y/x);
			}
			else if(x < 0 && y < 0) {
				three.add(y/x);
			}
			else if(x > 0 && y < 0) {
				four.add(y/x);
			}
			else if(x == 0 && y > 0) {
				hori.add(1.0);
			}
			else if(x == 0 && y < 0) {
				hori.add(2.0);
			}
			else if(x > 0 && y == 0) {
				hori.add(3.0);
			}
			else if(x < 0 && y == 0) {
				hori.add(4.0);
			}
		}
		int cnt = one.size() + two.size() + three.size() + four.size() + hori.size();
		System.out.println(cnt);
	}
	
	static int init(String str) {
		return Integer.parseInt(str);
	}
	
	static int init(char c) {
		return c -  '0';
	}
}

import java.io.*;
import java.util.*;

public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st;
    
		st = new StringTokenizer(br.readLine());
        int N = init(st.nextToken());
        int M = init(st.nextToken());
        
        int[] erda = new int[N];
        int[] origin = new int[M];
        
        st = new StringTokenizer(br.readLine());
        for(int i = 0; i < N; i++){
            erda[i] = init(st.nextToken());
        }
        
        st = new StringTokenizer(br.readLine());
        for(int i = 0; i < M; i++){
            origin[i] = init(st.nextToken());
        }
        
        Arrays.sort(erda);
        Arrays.sort(origin);
        
        int cntErda = 1;
        int cntOrigin = 1;
        
        int curErda = erda[0];
        int curOrigin = origin[0];
        
        for(int i =1; i < N; i++){
            if(erda[i] >= curErda + 100){
                cntErda++;
                curErda = erda[i];
            }
        }
        
        
        for(int i =1; i < M; i++){
            if(origin[i] >= curOrigin + 360){
                cntOrigin++;
                curOrigin = origin[i];
            }
        }
        
        System.out.print(cntErda + " " + cntOrigin);
	}

	static int init(String str) {
		return Integer.parseInt(str);
	}
}
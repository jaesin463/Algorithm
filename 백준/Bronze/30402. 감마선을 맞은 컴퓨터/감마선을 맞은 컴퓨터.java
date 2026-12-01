import java.io.*;
import java.util.*;

public class Main{
    public static void main(String[] args) throws IOException{ 
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;
    
        for(int i = 0; i < 15; i++){
            st = new StringTokenizer(br.readLine());
            for(int j = 0; j < 15; j++){
                char c = st.nextToken().charAt(0);
                if(c == 'w'){
                    System.out.print("chunbae");
                    return;
                }
                else if(c == 'b'){
                    System.out.print("nabi");
                    return;
                }
                else if(c == 'g'){
                    System.out.print("yeongcheol");
                    return;
                }
            }
        }
    }
}
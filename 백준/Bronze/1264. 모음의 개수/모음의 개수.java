import java.io.*;
import java.util.*;

public class Main{
    
    public static void main(String args[]) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String str = br.readLine();
        int[] cnt = new int[26];
        while(!str.equals("#")){
            for(int i = 0 ; i < str.length(); i++){
                if(str.charAt(i) - 'A' >= 0 && str.charAt(i) - 'A' <= 25)
                    cnt[str.charAt(i) - 'A']++;
                else if(str.charAt(i) - 'a' >= 0 && str.charAt(i) - 'a' <= 25)
                    cnt[str.charAt(i) - 'a']++;
            }
            int result = cnt[0] + cnt[4] + cnt[8] + cnt[14] + cnt[20];
            System.out.println(result);
            str = br.readLine();
            cnt = new int[26];
        }
    }
}
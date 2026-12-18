import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        int n = Integer.parseInt(br.readLine());
        String s = br.readLine();
        
        int count = 0;
        int idx = 0;
        
        while (idx < n) {

            int maxLen = Math.min(3, n - idx);
            
            for (int len = maxLen; len >= 1; len--) {

                if (idx + len < n && s.charAt(idx + len) == '0') {
                    continue;
                }
                
                int val = Integer.parseInt(s.substring(idx, idx + len));
                if (val >= 1 && val <= 641) {
                    idx += len;
                    count++;
                    break;
                }
            }
        }
        
        System.out.println(count);
    }
}

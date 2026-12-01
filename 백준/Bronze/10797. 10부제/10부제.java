import java.util.*;
import java.io.*;

public class Main {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int cnt = 0;
        
        int ban = sc.nextInt();
        
        int num;
        for(int i = 0 ; i < 5 ; i++){
            num = sc.nextInt();
            if(ban == num)
                cnt++;
        }
        
        System.out.println(cnt);
    }
}

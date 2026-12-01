import java.util.*;

public class Main{
    public static void main(String args[]) {
        int n;
        String name, acess;
        Map<String, Integer> map = new HashMap<>();

        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();

        for(int i = 0; i < n; i++) {
            name = sc.next();
            acess = sc.next();

            if(acess.equals("enter")){
                map.put(name, 1);
            }
            else {
                map.put(name, 0);
            }
        }

        List<String> list = new ArrayList<>();

        for(String tmp : map.keySet()) {
            if (map.get(tmp) == 1) {
                list.add(tmp);
            }
        }
        list.sort((a,b) -> b.compareTo(a));
        for(String tmp : list) {
            System.out.println(tmp);
        }
    }
}
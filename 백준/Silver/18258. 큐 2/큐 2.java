import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class Main {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringBuilder sb = new StringBuilder();
    static StringTokenizer st;
    static int N;
    static Deque<Integer> q = new LinkedList<>();

    static void solution() throws IOException{
        for(int i = 0 ; i < N; i++){
            st = new StringTokenizer(br.readLine());

            if(st.countTokens() == 2){
                st.nextToken();
                q.offerLast(Integer.parseInt(st.nextToken()));
                continue;
            }

            String order = st.nextToken();

            if(order.equals("pop")){
                sb.append(q.isEmpty() ? -1 : q.poll()).append("\n");
            } else if (order.equals("size")) {
                sb.append(q.size()).append("\n");
            } else if (order.equals("empty")) {
                sb.append(q.isEmpty() ? 1 : 0).append("\n");
            } else if (order.equals("front")) {
                sb.append(q.isEmpty() ? -1 : q.peekFirst()).append("\n");
            } else {
                sb.append(q.isEmpty() ? -1 : q.peekLast()).append("\n");
            }
        }

        System.out.print(sb);
    }

    static void make() throws IOException {
        N = Integer.parseInt(br.readLine());
    }

    public static void main(String[] args) throws IOException {
        make();
        solution();
    }
}
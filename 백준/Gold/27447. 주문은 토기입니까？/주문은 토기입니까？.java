import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

class Main {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer st;
    static int N, M;
    static int clientCounts = 0;
    static List<Integer> clients = new ArrayList<>();
    static final int MAX_TIME = 1_000_000;

    static void solve() {
        int pottery = 0;
        int coffee = 0;
        int backlog = 0;
        int clientPointer = 0;

        for (int t = 0; t <= MAX_TIME; t++) {

            // t_now가 손님 도착 시간
            if (t == clients.get(clientCounts)) {
                // 손님이 왔는데 준비된 커피가 없으면 실패
                if (coffee == 0) break;
                // 준비된 커피를 1 감소, 서빙 완료 1 증가
                coffee--;
                clientCounts++;
            }
            // t_now + M시간 이내 손님이 올 예정
            // 아직 모든 손님에 대한 판단이 안 됐고, t_now + M 시간 이내 손님이 추가로 올 예정
            else if (clientPointer < N && t + M >= clients.get(clientPointer)) {
                // 준비된 토기가 있는 경우 토기 1 감소, 커피 1 증가
                if (pottery != 0) {
                    pottery--;
                    coffee++;
                }
                // 준비된 토기가 없는 경우 토기 1 증가, 밀린 업무 1 증가
                else {
                    pottery++;
                    backlog++;
                }
                // 다음 손님에 대한 판단 준비
                clientPointer++;
            }
            // t_now의 여유시간
            else {
                // 밀린 업무가 있고, 토기가 있는 경우 토기 1 감소, 커피 1 증가, 밀린 업무 1 감소
                if (backlog != 0 && pottery != 0) {
                    pottery--;
                    coffee++;
                    backlog--;
                }
                // 커피를 만들기에 토기가 부족한 경우 토기 1 증가
                else {
                    pottery++;
                }
            }

            // 서빙 완료 수와 손님의 수가 동일한 경우 success, 동일하지 않은 경우 fail
            if (clientCounts == N) break;
        }

        System.out.print(clientCounts == N ? "success" : "fail");
    }

    public static void main(String[] args) throws IOException {
        make();
        solve();
    }

    static void make() throws IOException {
        st = new StringTokenizer(br.readLine());
        N = init(st);   // 손님의 수
        M = init(st);   // 커피가 흙탕물이 되는 시간

        st = new StringTokenizer(br.readLine());
        while (st.hasMoreTokens()) {
            clients.add(init(st));
        }
    }

    static int init() throws IOException {
        return Integer.parseInt(br.readLine());
    }

    static int init(StringTokenizer st) {
        return Integer.parseInt(st.nextToken());
    }
}
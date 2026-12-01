import java.io.*;
import java.util.*;

class Main {
    static BufferedReader br;
    static StringBuilder sb;
    static int N;
    static boolean flag;
    static Operation[] cmd;
    static boolean[][] memo;

    static class Operation {
        char op1, op2;
        int num1, num2;

        Operation(char op1, int num1, char op2, int num2) {
            this.op1 = op1;
            this.num1 = num1;
            this.op2 = op2;
            this.num2 = num2;
        }
    }

    public static void main(String[] args) throws IOException {
        br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        sb = new StringBuilder();

        int t = Integer.parseInt(br.readLine());
        for (int i = 0; i < t; i++) {
            input();

            solve();
        }

        bw.write(sb.toString());
        bw.close();
    }

    private static void solve() {
        calc(0, 1);

        if (flag) {
            sb.append("LUCKY");
        } else {
            sb.append("UNLUCKY");
        }
        sb.append('\n');
    }

    private static void calc(int depth, int num) {
        if (depth == N) {
            if (num == 0) flag = true;
            return;
        }

        if (memo[depth][num] || flag) {
            return;
        }

        memo[depth][num] = true;

        if (cmd[depth].op1 == '+') {
            calc(depth + 1, (num + cmd[depth].num1) % 7);
        } else {
            calc(depth + 1, (num * cmd[depth].num1) % 7);
        }

        if (cmd[depth].op2 == '+') {
            calc(depth + 1, (num + cmd[depth].num2) % 7);
        } else {
            calc(depth + 1, (num * cmd[depth].num2) % 7);
        }
    }

    private static void input() throws IOException {
        N = Integer.parseInt(br.readLine());
        flag = false;

        memo = new boolean[N][7];
        cmd = new Operation[N];

        for (int i = 0; i < N; i++) {
            String temp = br.readLine();
            cmd[i] = new Operation(temp.charAt(0), temp.charAt(2) - '0', temp.charAt(4), temp.charAt(6) - '0');
        }
    }
}
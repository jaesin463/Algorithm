import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

class Main {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer st;
    static int N;
    static String U;
    static int L;
    static final String FAIL = "NOT POSSIBLE";
    static final String ONLY = "NOT UNIQUE";

    static String solve() {
        if (U.length() == 2 * L) return FAIL;

        String S = "";

        // 조건1) 앞에 L개의 문자가 S인 경우 (S = U.Index(First Index(0) ~ L - 1))
        String first_front = U.substring(0, L);
        String first_back = U.substring(L);

        if (contrast(first_front.toCharArray(), first_back.toCharArray())) {
            S = first_front;
        }

        // 조건2) 뒤에 L개의 문자가 S인 경우 (S = U.Index(L ~ Last Index(2L)))
        String second_front = U.substring(0, L + 1);
        String second_back = U.substring(L + 1);

        if (contrast(second_back.toCharArray(), second_front.toCharArray())) {
            if (S.length() != 0 && !S.equals(second_back)) return ONLY;
            S = second_back;
        }

        return S.length() != 0 ? S : FAIL;
    }

    static boolean contrast(char[] str1, char[] str2) {
        int idx = 0;
        boolean flag = false;

        for (char c : str1) {
            // 두 포인터가 가리키는 문자가 다른 경우
            if (c != str2[idx]) {
                // 이미 포인터 이동을 했거나, 다음 문자도 다른 경우
                if (flag || c != str2[idx + 1]) return false;
                flag = true;
                idx += 1;
            }
            idx += 1;
        }

        return true;
    }

    public static void main(String[] args) throws IOException {
        make();
        System.out.print(solve());
    }

    static void make() throws IOException {
        N = init();
        U = br.readLine();
        L = U.length() >> 1;
    }

    static int init() throws IOException {
        return Integer.parseInt(br.readLine());
    }

    static int init(StringTokenizer st) {
        return Integer.parseInt(st.nextToken());
    }
}

/*
S / S + S = T / T + c = U
 */
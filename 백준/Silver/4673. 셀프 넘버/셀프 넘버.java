public class Main {
    public static void main(String[] args) {
        boolean[] generated = new boolean[10001];

        for (int i = 1; i <= 10000; i++) {
            int next = d(i);
            if (next <= 10000) {
                generated[next] = true;
            }
        }

        StringBuilder sb = new StringBuilder();
        for (int i = 1; i <= 10000; i++) {
            if (!generated[i]) {
                sb.append(i).append('\n');
            }
        }

        System.out.print(sb);
    }

    private static int d(int n) {
        int sum = n;
        while (n > 0) {
            sum += n % 10;
            n /= 10;
        }
        return sum;
    }
}

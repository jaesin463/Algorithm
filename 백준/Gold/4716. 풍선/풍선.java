import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.StringTokenizer;

class Team implements Comparable<Team> {
	int k, dA, dB;

	public Team(int k, int dA, int dB) {
		this.k = k;
		this.dA = dA;
		this.dB = dB;
	}

	@Override
	public int compareTo(Team o) {
		return Math.abs(o.dA - o.dB) - Math.abs(this.dA - this.dB);
	}
}

public class Main {
	static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
	static StringBuilder sb = new StringBuilder();
	static StringTokenizer st;
	static List<Team> team = new ArrayList<>();

	// n: 팀의 수, a, b: 방에 보관된 풍선의 수
	static int N, A, B, dis;

	static void solution() {
		dis = 0;
		for (int i = 0; i < team.size(); i++) {
			Team now = team.get(i);
			// A가 더 가까울 때
			if (now.dA < now.dB) {
				// A에 충분한 풍선이 남아있을 때
				if (A > now.k) {
					A -= now.k;
					dis += now.dA * now.k;
				} else {
					dis += now.dA * A;
					now.k -= A;
					dis += now.dB * now.k;
					A = 0;
					B -= now.k;
				}
			} else {
				if (B > now.k) {
					B -= now.k;
					dis += now.dB * now.k;
				} else {
					dis += now.dB * B;
					now.k -= B;
					dis += now.dA * now.k;
					B = 0;
					A -= now.k;
				}
			}
		}
		sb.append(dis).append("\n");
	}

	static void make() throws IOException {
		while (true) {
			st = new StringTokenizer(br.readLine());
			N = init(st);
			A = init(st);
			B = init(st);

			if (N == 0)
				break;

			team.clear();
			for (int i = 0; i < N; i++) {
				st = new StringTokenizer(br.readLine());
				team.add(new Team(init(st), init(st), init(st)));
			}
			Collections.sort(team);
			solution();
		}
	}

	public static void main(String[] args) throws IOException {
		make();
		System.out.println(sb);
	}

	static int init() throws IOException {
		return Integer.parseInt(br.readLine());
	}

	static int init(StringTokenizer st) {
		return Integer.parseInt(st.nextToken());
	}
}

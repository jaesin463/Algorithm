import java.io.*;
import java.util.*;

public class Main {

	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		int N = Integer.parseInt(br.readLine());
		int idx = 0;
		String[] word = new String[N];
		char start = ' ';
		char end = ' ';
		
		if (N == 1) {
			br.readLine();
			br.readLine();
			System.out.println(br.readLine());
			return;
		}
		
		for (int i = 0; i < N; i++) {
			String temp = br.readLine();
			word[i] = temp;
			if (temp.equals("?")) {
				idx = i;
			}
		}

		if (idx != 0) {
			start = word[idx - 1].charAt(word[idx - 1].length() - 1);
		}
		if (idx != N - 1) {
			end = word[idx + 1].charAt(0);
		}

		int M = Integer.parseInt(br.readLine());
		String result = "";
		
		Loop1: for (int i = 0; i < M; i++) {
			String str = br.readLine();

			if (start == ' ') {
				if (str.charAt(str.length() - 1) == end) {
					for (int j = 0; j < N; j++) {
						if (word[j].equals(str)) {
							continue Loop1;
						}
					}
					result = str;
				}
			} else if (end == ' ') {
				if (str.charAt(0) == start) {
					for (int j = 0; j < N; j++) {
						if (word[j].equals(str)) {
							continue Loop1;
						}
					}
					result = str;
				}
			} else {
				if (str.charAt(str.length() - 1) == end && str.charAt(0) == start) {
					for (int j = 0; j < N; j++) {
						if (word[j].equals(str)) {
							continue Loop1;
						}
					}
					result = str;
				}
			}
		}
		System.out.println(result);

	}
}

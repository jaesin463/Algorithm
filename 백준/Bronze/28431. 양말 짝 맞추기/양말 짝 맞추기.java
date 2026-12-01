import java.io.*;
import java.util.*;

public class Main {

	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		int[] socks = new int[10];
		for (int i = 0; i < 5; i++) {
			int temp = Integer.parseInt(br.readLine());
			socks[temp]++;
		}
		for (int j = 0; j < 10; j++) {
			if (socks[j] == 1 || socks[j] == 3 || socks[j] == 5) {
				System.out.println(j);
			}
		}

	}
}

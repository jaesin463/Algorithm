import java.util.Scanner;

public class Main {
	public static void main(String args[]) throws Exception {
		Scanner in = new Scanner(System.in);
		
		String str = in.next();

		StringBuffer sb = new StringBuffer(str);
				
		String rstr = sb.reverse().toString();
		
		if(str.equals(rstr)) System.out.print("1");
		else System.out.print("0");
		
	}
}
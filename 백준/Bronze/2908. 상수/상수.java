import java.util.Scanner;

public class Main {
	public static void main(String args[]) throws Exception {
		Scanner sc = new Scanner(System.in);

		String num1 = sc.next();
		String num2 = sc.next();
		
		StringBuffer sb1 = new StringBuffer(num1);
		StringBuffer sb2 = new StringBuffer(num2);
		
		String rnum1 = sb1.reverse().toString();
		String rnum2 = sb2.reverse().toString();
		
		if(Integer.parseInt(rnum1) > Integer.parseInt(rnum2)) {
			System.out.print(rnum1);
		}else {System.out.print(rnum2);}
		
		
	}
}